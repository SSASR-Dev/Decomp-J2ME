# Race logic of `RacingGame` (W810 build)

Names: `mappings/SonicRacing_SonyEricsson_W810_EN_IGP_EU_116/52-racing-game-race.names` (this document), plus `50-...flow.names`
(state machine, loading, track data) and `35-racer.names` (`RaceEntity` = `Cls_u`). Companion docs: `game-flow.md`, `track-format.md`,
`racer.md`. Everything here refers to `Cls_i` (RacingGame) unless another class is named.

Units: fixed point 4096 = 1.0, angles 2048 per circle, time in fixed seconds (4096 = 1 s, `milliToFixed`), speed in fixed m/s
(`kmhToFixedMetersPerSecond`), 1 road segment = 1024 progress units = 10 m, lateral +-2048 = road edges (`roadHalfWidth`),
6 lanes of 682 (`laneWidth`).

## 1. Frame order of state 42 (racing)

`stateRacing` -> `updateRaceFrame` (event logic, then `updateRace`) -> `drawRaceFrame`.

`updateRace(dt)`: dt is capped to 0.1 s, then

1. `detectSharpCurveAhead(player segment)` -> `isSharpCurveAhead` (curve run > `SHARP_CURVE_ANGLE` 40 deg: a drift may start).
2. `updateRacers(dt)`
   1. `player.update(dt)`; `updateAiPaceModes()` (AI pace phase, see 2); every AI `update(dt)` (`updateAi`);
   2. `RaceEffects` tick (`Cls_s`: popups, pooled sprite animators);
   3. every active projectile of `itemProjectiles` (pool of 10): `updateProjectile`, `updateTimers`;
   4. projectile hits (see 4): only racers within one segment (`isWithinOneSegment`) and lateral overlap (sum of both `hitboxWidths[5]`).
3. Two more `RaceEffects` updates (`Cls_s.m_c_494(dt)`, `Cls_s.m_c_489()`; purpose not decoded).
4. When the race is not finished and the event is not 10: if something moved the player behind the physics' back
   (`lastKnown*` differ) `correctPosition` re-applies it, then `updateCameraFollow(dt)` and the steering lean of the player kart.
5. `sortRacePositions()` (one bubble pass over `racers`, ranking by `getTrackDistanceTo`, laps first).
6. Slipstream of the player: racer one rank ahead < 4 segments ahead and lateral distance < own hitbox width ->
   `isSlipstreaming` (+1/16 acceleration, effect sprite 55).
7. `updateBackgroundScroll()` (sky/horizon) and `updateScreenShake(dt)`.

Event rules run in `updateRaceFrame` before this, per event type: `updateTimeAttack` (1), collect (2, counts rings, `ringLimit` caps),
`updateDriftContest` (3), `updateStopAndGo` (4), `updateLastButNotLeast` (5), `updateTutorial` (6), events 7..11 (timed zones).
All of them set `isRaceFinished`, `isEventSuccess` and the player's `racePosition` (0..2 = gold/silver/bronze, 3 = failed) when the
zone end is reached; `startFinishSequence` then plays the jingle (6 win / 7 lose) and `updateFinishSequence` waits for fire or 8 s.

Start: `stateRaceCountdown` -> `updateRaceStart`. Phases 0/1 camera intro (`updateIntroCamera` flies along `introCameraPaths`, keyframes
(segment, height, yaw, speed), linear interpolation by segment progress), 2..5 countdown, 6 GO, 7 -> state 42. Holding fire during
phase 6 charges `startBoostCharge` (max 1 s, `START_BOOST_MAX_CHARGE`); the player's `boostTimer = 2 * charge`.
Race grid presentation (state 39) uses `updateGridFlyBy`: the camera flies backwards along the grid and waits 1 s at every
second racer.

## 2. AI model

AI karts run the same physics as the player (`RaceEntity.updateAi` -> `updatePhysics`) but their `targetSpeed` is computed by
`RaceEntity.updateAiRubberBand` from the player's speed, and a pace mode `aiPaceMode` chosen by `updateAiPaceModes`.

* **Difficulty**: `initAiDifficulty`: `aiDifficultyPercent = 50 + 25 * (class - 1)` (class = 0/1/2 for 50/125/250 cc);
  the three speed floors `aiSlowMinSpeed/aiFastMinSpeed/aiCatchUpMinSpeed` are interpolated between their EASY and HARD constants by it.
* **Race phase** (`racePhase`): by the player's total progress: 0 first 20 segments, 1 first third, 2 second third, 3 last third.
  Every 3.5 s (phase 1), 2.5 s (phase 2), 1.5 s (phase 3) the game compares the player's rank to the last evaluated one: improved ->
  `assignCatchUpToRacerBehind` (mode 3 for the first racer more than 8 segments behind, 8192 units), worse -> `assignSlowDownToRacerAhead`
  (mode 2 for the first racer more than 8 segments ahead). In phase 0 all AIs get mode 1, in phase 1 racers in mode 2 behind the player
  or mode 3 ahead of it fall back to mode 4.
* **Target speed** in `updateAiRubberBand` (v = player's speed capped by the AI's own top speed; `rankFactor = (n - rank) / n`):
  * base `v' = lerp(2/3 v, v, rankFactor)`; `d = lerp(-2, 8, difficulty)` percent; `penalty = 10` percent when the player is crashed or accelerating;
  * mode 1 (normal): `v' * lerp(90, 100, rankFactor) / 100`, at least 20 % of the top speed;
  * mode 2 (slow): `v' * (lerp(85, 90, rankFactor) + d - penalty) / 100`, at least `aiSlowMinSpeed / 2`; the speed is forced to it;
  * mode 3 (catch up): `v' * (lerp(95,100) + d - penalty)` when the player is more than 1 segment ahead, else `lerp(100,105)`; at least
    `aiCatchUpMinSpeed` and the AI's own top speed; becomes mode 2 (half speed) as soon as it passed the player;
  * mode 4 (fast): `v' * (lerp(95,100) + d - penalty)`, at least `aiFastMinSpeed`, at most the AI's own top speed.
* **Warp**: an AI more than half a lap behind the player, or in mode 3 more than 6144 units behind with rank = player + 1, is
  teleported 4 segments behind the player. During the tutorial (step >= 4) the AI is pinned 6 segments ahead of the player; the rear-aim target is pinned 3 segments behind.
* **Lane choice**: `drawItemBoxObject` stores the lateral of every item box in view in `itemBoxLaneTargets`; `takeLaneCommand` hands it to an
  AI as `aiTargetLateral`, so AIs steer towards boxes; `updateAvoidance` steers around the racer ahead.

## 3. Item system

Item boxes are scenery objects (kind 1 of an event object, `drawItemBoxObject`, lane in bits 16..19). Collecting sets the lane bit in
`itemBoxCollectedMask[segment]` and starts the 2 s roulette (`RaceEntity.collectItemBox`, `rollItemByRank` with
`ItemTables.ITEM_ROLL_WEIGHTS`). Rings are kind 2 (1 ring) / 10 (10 rings): `drawRing`, `ringCollectedMask`. Boost pads kind 3 / 11 (wide):
`drawBoostPad` draws a perspective mapped image (two frames, switching every 16 frames; `RaceEntity.hitBoostPad`).

Projectiles live in `itemProjectiles` (RaceEntity kind 2). In `updateRacers` for every active one:
* homing (`heldItem` 3 in a projectile) hits only its `projectileTargetId`, when the lateral distance < sum of hitbox widths (or whenever it fired backward);
* straight/bouncing (6 / 0) hit the first racer inside the overlap.
A hit spins the victim out (`applyHit(16384)`, plus the effect animation and `jumpType` 6 bounce) unless its `powerState` is 1 (invulnerable),
4 (ghost) or 32 (All-Star); a trailing item (`trailingItemKind != -1`, e.g. a shield) is consumed instead
(`consumeTrailingItem`). When the player fired it, sound 11 is played; in the tutorial steps 5/6 a hit advances the step. The projectile is
deactivated afterwards.

`dynamicRoadObjects` (`addDynamicRoadObject`): world anchored records (kind, segment, lateral, ...) created when items are dropped
or exploded on the road. `RaceEntity.applyTrackBoundsAndTriggers` tests them (same segment, progress > 400, lateral width 256, or 2048
for the explosion kinds 2/3); contact spins the kart out. They are drawn by `drawRoadsideObjects` with `AlphaSpriteAnimator`s taken from the `RaceEffects` pool.

## 4. Collision model

* **Racer vs racer** (`RaceEntity.testRacerCollision`): segment difference <= 1 and lateral overlap of the hitbox widths -> bump flags
  (`COLLISION_HIT_FLAGS`), `applyHit`.
* **Racer vs road edges**: `getLeftRoadEdge/getRightRoadEdge(segment)` = `+-roadHalfWidth`, moved in by `laneWidth` for blocked
  lanes (`segmentRoadFlags` bit 0/1) and out by `shoulderWidth` for walls (bits 2..5). Movement always goes through
  `moveInRoadSpace(segment, lateral, progress, dLateral, dProgress, isCamera)` which clips the lateral movement against the edges
  of the segments crossed (with `isCamera` the walls are not applied). Results are written
  to `resultLateral/resultProgress/resultSegment`; `moveByHeading(segment, lateral, progress, distance, angle, ...)` is the
  polar front-end (`dx = distance * sin(angle)`, `dy = distance * cos(angle)` in segment space).
* In a curve the segment is a trapezoid: a lateral offset `x` makes the segment `1024 + x * tan(curve)` long (`getSegmentLengthAtLateral`),
  `convertToSegmentFrame` re-expresses a position in the frame of an earlier segment; all of this uses `Cls_p.tan/cos` tables.
* **Racer vs scenery**: scenery objects with a collision range (`getSceneryCollisionRange(objectCode, segment)` -> `sceneryRangeMin/Max`
  from `sceneryCollisionExtents`) block the racer when its lateral position is inside; the left or right variant is chosen by object
  code bit 11. `isEventObjectForCurrentVariant` / `getEventObjectLap` select which event objects exist in the current variant and lap.
* **Hill crests** launch the kart when the slope drops more than 9 deg between segments (`HILL_CREST_LAUNCH_ANGLE`), `getSlopeGradient` gives
  the slope as a fraction.

## 5. Camera

State: `cameraSegment`, `cameraProgress`, `cameraLateral`, `cameraYaw`, `cameraPitch`, `cameraHeight`, `cameraDistanceBehind` (750), `cameraLag`.
Mode presets (`setCameraMode`): focal length 150, height 256, distance 750 (only mode 0 is used).

`updateCameraFollow(dt)`:
1. `cameraHeightOffset` ("maybeSmoothedPlayerValue") eases halfway towards the player's `heightAboveGround` (jumps lift the camera);
2. `updateCameraYaw`: `targetYaw = bodyAngle` (no drift) or `(|heading| + driftCameraYaw) * driftDirection` (drifting), limited by
   `MAX_HEADING_ANGLE` 25 deg (`SHARP_CURVE_ANGLE` 40 deg while drifting); the yaw follows with time constant 0.4 s, max 25 deg per step
   (`CAMERA_YAW_EASE_TIME/MAX_STEP`);
3. `cameraLag`: grows while the kart accelerates (target `topGearSpeedRange * accumulatedTime / gearResistance`, up to 300 units, 3200 when
   aiming backward, 100 when drifting), eases back when braking (`CAMERA_LAG_*`); the camera distance is `cameraDistanceBehind + cameraLag`;
4. `moveByHeading(player position, distance behind, yaw + 180 deg)` moves the camera behind the kart through the road segments, follows
   forks, and keeps the camera at the kart's lateral limit when the kart is off-road (`offRoadState == 2`);
5. `cameraPitch` eases towards the slope of the camera segment with `6 * dt`; `cameraYaw` is corrected by the curves crossed.

When the race is over (`isRaceFinished`), the camera drives itself: `moveCameraAlongRoad(distance = 7/8 of the speed, lateral)` and
slowly pans to the road centre. `initCamera` (race start) places it 750 units behind the player; for event 10 it starts rotated 30 deg.

## 6. Pseudo-3D road renderer

Entry: `drawRoadScene(isMenuPreview)`.

1. **Camera frame**: progress inside the segment is corrected for the curve length (`cameraProgress * 1024 / segmentLength`), the
   start lateral/depth are computed from `cameraYaw + cameraYawExtra`.
2. **`projectRoadSlots(isFirstRoad, segment, heading, x, depth, y)`** builds 17 slots per road. Slot `n` stores the segment index, camera space
   position (`slotCameraX / slotCameraDepth / maybeSlotCameraY`) and heading (`slotHeading`). The next slot is
   `pos += dir >> 2` (1024 units, `dir = (-sin heading, cos heading, sin pitch)` as 4096-fixed vectors, `slotDirX/Z/Y`), then
   `heading += segmentCurve[next]` and `pitch = segmentSlope[next] - (cameraPitch + cameraPitchOffset)`. Fork tables A/B
   (`ai_ay`, `ai_az`) make the walk jump to the branch segment; the second road is projected into slots 18..34
   (`walkCameraSpaceAlongRoad` aligns it).
3. **Projection** (`maybeProjectRoadPoint`): `scale = focal * 4096 / max(depth, 200)`, `screenX = centerX + x * scale >> 12`,
   `screenY = horizonScreenY - y * scale >> 12`, `roadWidth = 2 * roadHalfWidth * scale >> 12` (at least 25 px).
   Slots with heading beyond 120 deg (`MAX_VISIBLE_HEADING`) are skipped.
4. **Ribbons** (`projectRibbonAnchors`, `drawRibbons`): translucent textured strips between linked anchors; the tables are allocated but never
   filled by the shipped tracks.
5. `computeStripBottoms` (pre-pass) finds the highest road row (`roadTopY`) and each slot's bottom.
6. `drawSkyAndHorizon`: sky colour, sky sprite layer, horizon panorama (up to 3 copies, animated every 4th frame), haze gradient on tracks 3 and 5.
7. **`drawRoadSegments(isFirstRoad)`** (named in file 50) loops slots from far to near. For each slot pair: lane markings/blocked lanes
   (`segmentRoadFlags`), palette colours from `roadPalettes` (stripe `segment & 1`), optional edge strips of the `surfaceStyle`
   (`drawLeftRoadEdgeStrip` / `drawRightRoadEdgeStrip`), the ground to the left and right (`drawGroundSides`, honours `roadsideGroundHill`)
   and the roadside backdrop images (`drawRoadsideBackdropBands`) all as triangles/rects (`fillTriangleClipped`, `fillRectClipped`).
   **Distance fog**: `fade = ((depth - fogStartDistance) << 8) / (17408 - fogStartDistance)` (0..256) and `blendColors(fogColor, color, fade)`
   with `fogColorGround` for road/ground and `fogColorObjects` for edges and scenery. The start line is `drawStartLineRow`.
8. **Entities**: `projectRaceEntity` finds each racer's slot (`visibleSlot`), projects it (`RaceEntity.projectToScreen`) and inserts it into
   `slotEntities[slot]` sorted by progress.
9. **`drawRoadsideObjects(hasSecondRoad)`** goes far -> near. Per slot `as_q[segment * 20 + k]` (`segmentObjects`), high nibble:
   `0x1000` scenery set (`drawSceneryObject`; `& 0x300` flags objects drawn before the ground bands), `0x2000` event object
   (`drawEventObject`: item box, ring, big ring, boost pad via `eventExtraInts`), `0x4000` / `0xA000` boost pad (normal / wide),
   `0x5000` / `0x7000` scenery sets 7 and 8 at a lane, plus the moving hazard (`movingHazardLateralA/B`, bouncing between the lane borders
   at 20 units/frame), `dynamicRoadObjects` and finally the racers/projectiles of the slot (`RaceEntity.draw`).
   Scenery elements: type 0 colour, 1 rectangle, 2 polygon (`drawSceneryPolygon`, optional sprite mapping), 3 line, 6 animated sprite
   (lap time boards use sprite digits taken from `racerTotalTimes`). They are scaled by `focal / depth` and faded with the same fog
   formula (`blendColors(fogColorObjects, colour, fade)`; on tracks with the sun the colour near the sun is brightened, `getSunGlareColor`).
10. Effects (`RaceEffects.drawPopups`), then the speed lines (`drawSpeedLines`, only while boosting) and in `drawRaceFrame` the weather
    layer and the HUD.

**Weather** (`drawWeather`, `weatherType`): 1 = sun glare: `updateSunPosition` puts the sun on the horizon scroll, `drawWeatherType1` draws four
lens flare images along sun -> screen centre at `SUN_GLARE_OFFSETS`; 2 = rain: ground splashes (a grid of 14 columns x 1/3/5 rows of sprite 57
animations, chosen by `RainConstants.RAIN_SPLASH_FRAME_TABLE[speedStep][column]`) and screen drops (sprite 56, 17 frames, more of them the
faster the kart: `max(speed% / 20 * 5, 1)` new per frame; edge variants by screen position); 3 = none.

## 7. Race events

| event | rule |
|---|---|
| 1 time attack | timer runs inside the zone (`zoneStart`..`zoneEnd` in segments incl. laps); when `segmentTotal >= timeAttackZoneEnd` the run ends, compared with gold/silver/bronze; the three best times per track are kept (`insertTimeAttackRecord`) |
| 2 collect | rings counted (`ringLimit` caps `ringCount`), success when `ringCount >= gold threshold` at the end |
| 3 drift | `driftScore += dt / 10` while the player drifts and moves; thresholds gold/silver/bronze, zone `driftZoneStart..End` |
| 4 stop and go | traffic light `stopAndGoLightFrame` 0 green, 1 yellow, 2 red with `stopAndGoPhaseTimer`; moving during red adds `STOP_AND_GO_PENALTY_TIME` (10 s) to `stopAndGoScore`, spins the kart and restarts the red phase with 3 s; if the player stands still at the end of red he gets a speed item (`heldItem 2`); lower score is better, success `score <= best` |
| 5 last but not least | every second `lastButNotLeastScore += LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[rank]` (1 point for first .. 6 for last), the player wins when he finishes first |
| 6 tutorial | steps `tutorialStep` 0..9 (steer, brake, item box, use items, collect 10 rings); `tutorialStepTimer` shows "done" for 0.5 s |
| 7..11 | timed zones with three medal times (`eventTimerEvent7` .. `eventZoneEndEvent11`); event 10 additionally ends when the objects (`eventStateEvent10` 2 = failed, 3 = goal) say so, event 11 is won by being first at the zone end |

Position bookkeeping: `lap`/`segmentIndex` of each racer, `lapCount` laps, `racePosition` from `sortRacePositions`, totals in
`racerTotalTimes`, `lapTimes`, `bestLapTime`. `isRaceFinished` freezes sorting and switches the camera to its self-driving mode.

## Open points

* Exact meaning of `aai_h` columns [0],[1] (colours) and [2] (particle frame) and the kinds of `dynamicRoadObjects`; the `ai_U` skill
  table is all 100 in the shipped data.
* `stopAndGoPhaseTime1/2` (6 s / 8 s): which light colour each belongs to is inferred from the order green -> yellow -> red.
* `z_P` is used both as "music suppressed" (file 50) and in `startFinishSequence`; probably two fields merged by the obfuscator, not yet separated.
