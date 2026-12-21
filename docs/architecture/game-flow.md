# Game flow of RacingGame (W810 build)

`RacingGame` (`Cls_i`) extends `GameEngine`. The engine calls `updateAndRender()` once per frame; the game runs a **state machine** with
phases. All of this is static state in `RacingGame`. Names below are the ones from `mappings/.../50-racing-game-flow.names`.

```
GameEngine.paintFrame -> updateAndRender -> runFrame
runFrame:  if isStateJustEntered { clear keys; dispatchState(0 = enter) }
           dispatchState(1 = update)           (reads input, changes state with pushState / pushOrRewindToState / popState)
           clear the screen
           dispatchState(2 = draw)
           if isStateChangePending { dispatchState(3 = exit); gameState = nextGameState; isStateJustEntered = true }
           drawSoftKeys()
           music tick (SoundManager or SimpleAudioPlayer)
```

Phases of `dispatchState(phase)`: 0 enter, 1 update, 2 draw, 3 exit, 4 resume (`showNotify`), 5 pause (`hideNotify`). `dispatchState`
also runs the music restart timer (`musicRestartCountdown`) after resume.

## State stack

`pushState(s)` pushes `s` on `stateStack` (32 entries) and switches; `popState()` goes back to the entry below;
`pushOrRewindToState(s)` first looks for `s` in the stack and, if it is there, cuts the stack back to it (so "back" navigation never
grows the stack), else pushes it. Menus use `popState` for the BACK soft key.

## Loading

Whole-screen loading is a state of its own (4). Before entering it `setLoadingTarget(flags, nextState)` is called; state 4 runs
`startLoading(flags)` on enter and one `stepLoading()` per frame in the update phase, drawing the progress bar
`loadProgress / loadProgressTotal`. When done it enters `stateAfterLoading` (immediately for 5, 6, 17, 38, else after fire is pressed
("PRESS 5 TO CONTINUE")).

| flags | job | steps | progress total | function |
|---|---|---|---|---|
| 4 | (re)load the menu resources: text pack, game tables (pack 6), event tables (pack 14), sprites, sounds | 18 | 142 | `loadMenuStep` |
| 2 | load a race coming from the menus (first unloads the menu-only sprites) | 56 | 241 | `loadRaceStep(false)` |
| 8 | load the next race / retry coming from a race (first unloads the old race, `unloadRace`) | 56 | 241 | `loadRaceStep(true)` |

`stepLoading` is `if (flags & 2) loadRaceStep(false) else if (flags & 8) loadRaceStep(true) else if (flags & 4) loadMenuStep()`, then
advances `loadStep`, `loadProgress`. Steps that loop (sprite lists) rewind `loadStep` and advance `loadSubIndex`.

Menu load steps (`loadMenuStep`, `loadStep` 0..17): 0 `unloadRace` + reset key map, 1 open text entry 2 + `loadGameTables` (pack 6) + `m_X_71`
(pack 3 driver sprite table) + `loadEventTables` (pack 14) + initial sprite requirements, 2 pack 10 image 5, 3 mark the sprites to load,
4 and 6 loop over the marked sprites of pack 9 (`loadMenuSprite`, then `prepareRequiredSprite`), 7 duplicate palettes for the driver sprites,
8 free the unneeded driver sprites, 10-13 load the two fonts from pack 4, 14-15 load all 23 sound effects from pack 8, 16 pack 8 music,
17 start the IGP client and build the sound id table.

Race load steps (`loadRaceStep`, 0..55): 0 free the previous stuff, 5 `m_ai_360` (menu->race), **6 `loadTrackData(raceTrackIndex)`** (pack 13, see
`track-format.md`; also sets the lap length `i_C = 70 + 15 * class`), 7 horizon/sky sprites of pack 9 + start of the background images in pack 10, 8 overlay image,
9 / 10 loop: background images `backgroundImageIds` -> `Image` -> pixel arrays, 11-13 racer sprites and the 10 item projectiles (pack 3 `m_Y_74`, `m_Z_77`),
14 text entry 3 (in-game strings), 16-18 marked UI sprites, 19-26 HUD/effect sprites (`m_ak_365`), 27 `hudSprite61`,
**28..33 `RaceEffects.preloadStageSprites(stage)`** (the stage number is the step number), 34 per-track objects, 35-36 sprite effect pre-rendering
(`m_b_412`/`m_a_99` calls of the effect classes) and the effect objects of every racer, 43-46 effect/driver sprites, 47-49 pack 12 (`.spr` sprites), 50 frees the 92 race
sprite slots, 51 `selectRaceMusic`, 54 weather (`m_aj_362`, `weatherType == 2` -> `m_bv_483`), 55 `isRaceLoaded = false`
(so state 40 will call `startRace` on its first frame).

## State table (`gameState`)

Text ids refer to the text pack (`EN`, entry 2 = menus, entry 3 = in-game).

| state | handler | screen | next states / notes |
|---|---|---|---|
| -1 | `stateExit` | quit | sets `GameEngine.loopState = -1` |
| 1 | `stateBoot` | (no screen) | `loadSaveData` (RMS `Sonic_Racing`), allocates sprite tables, `initSoundSystem`, then push 2 |
| 2 | `stateLegalScreens` | Gameloft logo 0-3 s, legal text 3-6 s, "also available on ..." 6-9 s | the common sprites load during the logo; after 11 s: 4 (loading menu resources -> 5) when `hasSoundQuestion` is false, else 3 |
| 3 | `stateSoundPrompt` | "DO YOU WANT SOUND?" ON/OFF | left/right toggles, fire: `setSoundEnabled`, `setLoadingTarget(4, 5)`, push 4 |
| 4 | `stateLoading` | progress bar, tip text, track picture for races | see Loading; target = `stateAfterLoading` |
| 5 | `stateTitle` | title screen, blinking "PRESS 5" | fire -> push 6 (and save) |
| 6 | `stateMainMenu` | main menu: PLAY, PLAY MORE GAMES, OPTIONS, HELP, ABOUT, QUIT | targets 17, 46, 30, 31, 32, 7 (entry 17 goes to the tutorial prompt 45 instead while `m_k_627(3)` is false, i.e. before the first race is unlocked/played) |
| 7 | `stateConfirmQuit` | "EXIT GAME?" / "ARE YOU SURE?" NO/YES | yes -> -1 |
| 8 | `stateConfirmBackToMenu` | "BACK TO MAIN MENU?" | yes -> loading (flags 4) -> 6 |
| 9 | `stateConfirmRetry` | "RETRY?" | yes -> 40 |
| 10 | `stateConfirmReset` | "RESET" "ARE YOU SURE?" | yes -> `resetSaveData`, save |
| 12 | `stateTrackSelect` | "SELECT TRACK" (list of the tracks of `eventsByType[selectedEventCategory]`) | fire -> `setRaceTrack`, loading flags 2 -> 40 (normal race) / 41 |
| 14 | `stateVehicleSelect` | "SELECT VEHICLE" with stats (ACCEL, WEIGHT, SPEED, HANDLING, OFFROAD) | -> 16 (cup) or 12 (trackselect) |
| 15 | `stateMissionSelect` | "MISSIONS": COLLECT / DRIFT / STOP AND GO / LAST BUT NOT LEAST | -> 14 |
| 16 | `stateCupSelect` | "TROPHY": DIAMOND / CLUB / HEART / SPADE cup | fire -> loading flags 2 -> 40 / 41 |
| 17 | `statePlayMenu` | "PLAY": TROPHY, ARCADE, TIME ATTACK, MISSIONS, TUTORIAL | -> 18, 18, 14, 15, 45 |
| 18 | `stateClassSelect` | "SELECT CLASS": 50CC / 125CC / 250CC (`menuSelections[18]`) | -> 14 |
| 30 | `stateOptions` | OPTIONS: sound, vibration, reset game | |
| 31 | `stateHelp` | HELP text | |
| 32 | `stateAbout` | ABOUT: version (JAD `MIDlet-Version`), support addresses, scrolling credits | |
| 33 | `statePauseMenu` | pause menu (RESUME, OPTIONS, HELP, RESTART, MAIN MENU, QUIT), opened with the soft key / key 18 from 41 and 42 | |
| 34 | `stateInGameOptions` | sound, vibration | |
| 35 | `stateInGameHelp` | help pages | |
| 36 | `statePostRaceMenu` | NEXT RACE / RETRY / MENU | after modes 2, 3 and the last race |
| 37 | `stateRatePrompt` | "DID YOU LIKE THIS GAME?" | |
| 38 | `stateCupResult` | YOU LOST / CONGRATULATIONS, ring medal, unlock messages | |
| 39 | `stateRaceGridIntro` | grid presentation with racer names, "PRESS 5 TO CONTINUE" | normal races only; fire -> 41 |
| 40 | `stateRaceBriefing` | pre-race screen; runs `startRace` when `isRaceLoaded` is false | normal race -> 39, else -> 41 |
| 41 | `stateRaceCountdown` | camera intro + 3-2-1-GO (`raceStartPhase`) | phase 7 -> 42; fire at GO charges the start boost |
| 42 | `stateRacing` | **the race**: update = `updateRaceFrame`, draw = `drawRaceFrame` | soft key -> 33; `finishRace` -> 43 / 36 / 38 / 6 |
| 43 | `stateRaceResults` | race result table with championship points | -> 36 (last race), or loading flags 8 -> 40 (next race of the cup), or 38 |
| 45 | `stateConfirmTutorial` | "PLAY THE TUTORIAL?" | yes -> 41/event type 6 |
| 46 | `stateMoreGames` | IGP "play more games" | |

Typical paths:

```
1 -> 2 -> (3) -> 4(menu res) -> 5 -> 6 -> 17 -> 18 -> 14 -> 16 (trophy) / 12 -> 4(race, flags 2) -> 40 -> 39 -> 41 -> 42 -> 43 -> 4 (flags 8, next cup race) -> 40 ...
                                                                                                          \-> 36 -> 4 (flags 4) -> 6
42 -> 33 (pause) -> 34 / 35 / 8 / 9 / 7
```

`finishRace` (`m_G_20`) chooses the screen by `raceEventType`: 0, 1, 4, 5 -> 43; 2, 3 -> 36; 6 (tutorial) -> loading(4, 6); others -> loading(4, 38).

## Race selection variables

- `selectedEventCategory` (`i_cg`) = category chosen in the menus (0 normal race / trophy / arcade, 1 time attack, 2 collect, 3 drift, 4 stop and go, 5 last but not least, 6 tutorial): picks the list `eventsByType[category]` of `(track, variant)`
  pairs. `isCupMode` (`z_l`) = trophy cup (3 races `CUP_TRACKS[menuSelections[16]]`, championship points `CUP_POINTS_BY_PLACE = 8,6,4,3,2,1`, `cupRaceIndex`).
- `setRaceTrack(track, isCup)` fills entry `currentRaceIndex` of the per-race arrays `raceTrackSlot/raceTrackIndex/raceVariantIndex/raceEventType/raceTrackNames/raceModeNames`.
  `raceEventType` = `eventParams[track][variant][0]` (pack 14).
- The player picks vehicle (`menuSelections[14]`), class (`[18]`, 0..2 = 50/125/250 cc, used for the AI strength) and lap choice (`[13]`).

## Event types (`getRaceEventType`)

| type | name (text 151+type) | per frame logic | init |
|---|---|---|---|
| 0 | NORMAL RACE | in `updateRaceFrame`: finishes when `player.lap > lapCount` | |
| 1 | TIME ATTACK | `updateTimeAttack` | `initTimeAttack` (also type 12) |
| 2 | COLLECT CONTEST | in `updateRaceFrame`: finishes after the lap; success if collected rings >= gold threshold | |
| 3 | DRIFT CONTEST | `updateDriftContest` | `initDriftContest` |
| 4 | STOP AND GO | `updateStopAndGo` | `initStopAndGo` (random 8-12 s) |
| 5 | LAST BUT NOT LEAST | `updateLastButNotLeast` | `initLastButNotLeast` |
| 6 | TUTORIAL | `updateTutorial` | |
| 7-11 | (supported by the code, absent from the W810 pack 14) | `maybeUpdateEvent7..11` | `maybeInitEvent7..11` |

## The race frame (state 42)

`stateRacing` update: handles the pause key, `updateRaceFrame()`; draw: `drawRaceFrame()`.

`updateRaceFrame` (dt = `frameDeltaFixed`):

1. event type logic (table above) can set `isRaceFinished` / `isEventSuccess`;
2. racer times: `racerTotalTimes[racerId] += dt` for racers still racing, `lapTimes[player.lap-1] += dt`; at a lap change the best lap time is updated and,
   when a racer finished the last lap, the remaining racers get an estimated time from their distance (plus 50 ms per position);
3. `updateRace(dt)`:
   1. dt is capped to 0.1 s; `detectSharpCurveAhead(playerSegment)` (>40 degrees of same-direction curve -> `isSharpCurveAhead`);
   2. `updateRacers(dt)`: player `RaceEntity.updatePhysics`..., AI karts, `RaceEffects` update, item projectiles `updateProjectile` and kart/projectile collisions;
   3. `RaceEffects` update; unless finished: the camera follows the player (`updateCameraFollow`: smoothed camera segment/progress/lateral,
      yaw eased towards the player heading (limit 25 deg normal / 40 deg drifting), pitch from the segment slope, `cameraHeight` 256 and `cameraDistanceBehind` 750 progress units in the default mode) and `player.m_g_575`;
   4. `sortRacePositions` (one bubble pass over the racers by lap and distance), slipstream detection for the kart ahead (`player.isSlipstreaming`),
      `updateBackgroundScroll`, `updateScreenShake`;
4. `updateHudAnimation`, new random `speedLines`;
5. when `isRaceFinished` and the end-delay is over: `finishRace`.

`drawRaceFrame` -> `drawRoadScene(false)`:

1. `projectRoadSlots(true, cameraSegment, yaw, lateral, progress, height)` projects the 17 visible segments (slot 0 = nearest) into `slot*` arrays
   (camera space x/depth/y, screen x/y/width, heading); when a fork exists (`hasSecondRoad`) a second road is projected into slots 18..34;
2. sky and horizon layers (`skyLayerSpriteId`, `horizonSpriteId`, background images with `fogStartDistance`);
3. `drawRoadSegments` back to front (alternating `roadPalettes`, `surfaceStyle` stripes, shoulders/walls from `segmentRoadFlags`), `drawRoadsideObjects` (`segmentObjects` sprites,
   racers via `projectRaceEntity`/`RaceEntity.draw`, item projectiles, `RaceEffects.draw`);
4. weather (`drawWeatherType1/2`), speed lines, `drawHud`.

Camera: position = (`cameraSegment`, `cameraProgress` = player progress - `cameraDistanceBehind`, `cameraLateral`), orientation `cameraYaw/cameraPitch` and
`cameraHeight`; see `initCamera`, `setCameraMode`.

HUD (`drawHud`) draws the elements enabled in `hudElementMask`, chosen by `setHudLayout` in `startRace` per event type
(1 portraits + position, 8 lap counter, 512 collected counter, 1048576 item box, ... counters of the events).

## Save data (RMS)

| store | writer | content |
|---|---|---|
| `Sonic_Racing` | `saveGameData` | version byte, unlocks, scores, sound/vibration flags (ints at fixed offsets, see `loadSaveData`) |
| `Sonic_Racing_Time_Attack` | `saveTimeAttackRecords` | count + best times (3 per time-attack track) |
| `Sonic_Racing_Mode_Record` | `saveModeRecords` | count + best scores of stop-and-go and last-but-not-least |
