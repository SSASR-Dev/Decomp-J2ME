# Racer / race entity (W810 build)

Names: `mappings/SonicRacing_SonyEricsson_W810_EN_IGP_EU_116/35-racer.names`.
Classes: `Cls_u` = **RaceEntity**, `Ifc_ac` = **RacerTuning**, `Ifc_aa` = **ItemTables**.

## What `Cls_u` is

One class, three kinds of object (`entityKind`, field `i_b`):

| kind | what | created |
|---|---|---|
| 0 | the player kart (`Cls_i.ou_a`) | `new Cls_u(0)` |
| 1 | AI kart (`Cls_i.aou_a[0..n-2]`, the player is stored last) | `new Cls_u()` then `initAsAiRacer` |
| 2 | item projectile, pool of 10 (`Cls_i.aou_b`) | `new Cls_u(2)`, taken by `spawnProjectile` |

`-1` = unused default object. All karts live in `Cls_i.aou_a` (rank order is `racePosition`, 0 = first).
Everything happens on a one-dimensional road: there is no world x/y/z. The game is a pseudo-3D "road strip" racer.

## Units and fixed point

* Fixed point: 12 fractional bits (`GameEngine.FIXED_ONE` = 4096). Angles: 2048 units per circle, written `n * Cls_p.i_fp / 360`.
* **Time / dt**: fixed seconds, 4096 = 1 s. `Cls_i.m_p_660(ms)` = `ms * 4096 / 1000` (renamed `milliToFixed`; it is also
  used for millimetres -> fixed metres). The frame dt (`Cls_i.i_eq`) is capped at 0.1 s. Effect animators (`Cls_r`/`Cls_b`)
  appear to use the same unit for their duration (e.g. 3000 = 0.73 s), although their names say "Ms".
* **Speed**: fixed m/s. `Cls_i.m_q_665(kmh)` = `kmh * 4096 * 10 / 36` (`kmhToFixedMetersPerSecond`). Top speeds of the
  tuning table are 130..320 km/h.
* **Track position**: `segmentIndex` (0..`Cls_i.i_dI`-1) + `segmentProgress` 0..1023 + `lap`. One road segment = 1024 units = 10 m
  (`trackUnitsToMeters`, `distanceInTrackUnits`). Distances between racers (`getTrackDistanceTo`) are in 1/1024 segments, e.g.
  `SLIPSTREAM_RANGE` 4096 = 4 segments = 40 m.
* **Lateral position** `lateralPosition`: offset from the road centre in the same units; road half width `Cls_i.i_dE`,
  lane width `Cls_i.i_dH`. `headingAngle` is relative to the road direction (clamped to +-25 deg, `Cls_i.i_az`), road curvature per
  segment is `Cls_i.ai_au[segment]`, so a car "turns with the road" by adding the curvature differences it crosses (`moveAlongTrack`).
* Trig (engine, `Cls_p`): `m_y_697(a)` is a **cosine** table lookup in angle units; sine is `m_y_697(a - ANGLE_90)`.
  `m_h_592` is a fixed multiply, `m_x_693` rounds fixed to int.

## Physics model

Per frame (`update` -> `updatePlayer`/`updateAi` -> `updatePhysics`):

1. **Gears.** `gearTopSpeeds[]` (per-gear top speeds, from the vehicle table `Cls_i.aaai_a[statsIndex][0]`) and
   `gearAccelResistance[]` (table row 1). The current gear follows the speed (`updateGear`). `getTopSpeed()` = last gear
   top speed * engine class percent (`Cls_i.i_C`).
2. **Target speed** `targetSpeed`: 0 while braking/coasting (`throttleMode` 0/1/3), otherwise `computeSurfaceTopSpeed()`
   (gear top speed reduced by off-road and the surface cap). The player accelerates automatically; the brake key is held-to-slow.
3. **Acceleration** `computeAcceleration()` ~ `(gearSpeedRange * 100 << 4) / (surfaceTraction% * gearAccelResistance)`,
   times a slope term and, on the road, a per-race random factor `accelScale` (0.75..1.0). `speed += dt * accel >> 4`.
   `boostTimer > 0` (boost pad, speed item, rings) multiplies deceleration x4 / acceleration x16, so boost is almost instant.
4. **Deceleration** `computeDeceleration()` (vehicle `baseDeceleration`, surface drag, slope). Braking ramps the deceleration up
   to +60 % over `BRAKE_RAMP_TIME` (3 s).
5. **Slipstream** (`isSlipstreaming`): the player gets +1/16 acceleration and top speed when it is < 40 m behind the racer one
   rank ahead and within its hitbox width.
6. **Surfaces**: `Cls_i.ab_t[2*segment+1]` is the surface type; `Cls_i.aai_h[type]` holds the colours, the dust frame and
   `{traction %, drag %, top-speed %, steering penalty %}` at indices 5..8. `offRoadState` 0 = on road, 1..3 = off/edge.
   Surface type 6 = pit/void: the kart falls (`isFallingOffTrack`, 20 frames) and respawns (`updateRespawn`).
7. **Jumps**: `heightAboveGround`, `verticalVelocity` (gravity is subtracted each frame: 1800 or 2200 per second-unit), `jumpType`:
   1/2 = surface 5/6 coming up, 3 = ramp, 4 = hill crest (slope drop > `HILL_CREST_LAUNCH_ANGLE` 9 deg), 5 = hop key, 6 = bump,
   7 = marker. After landing the controls are locked for 0.15 s.
8. **Steering/drift** (`updateSteeringAndDrift`): `headingAngle` is the travel direction, `bodyAngle` is where the car points.
   Without a drift both follow the steering with `applySteeringGain` (x1.5) and an assist (`applySteeringAssistGain`, x0.4,
   `steerAssistAngle`). A drift (`startDrift`) needs speed >= 120 km/h, a curve sharp enough (`Cls_i.z_N`) and the steer key held for
   0.49 s (`steerHeldTime` > `driftStartDelay`). While drifting `driftSlipAngle` (<= 50 deg) separates the two angles with the
   speed-dependent gains in `RacerTuning`. `driftDirection` is -1/+1.
9. **AI** (`updateAi`): same physics with the skill percents `aiTopSpeedPercent/aiDecelPercent/aiAccelPercent` (from
   `Cls_i.ai_U`, rows of 7), rubber banding `updateAiRubberBand` (`aiPaceMode` 1..4 by distance to the player and difficulty
   `Cls_i.i_es` 50+25*(class-1)), avoidance of the racer ahead (`updateAvoidance`, `avoidDirection`) and scripted lane commands
   (`aiTargetLateral`, `Cls_i.ai_R`).

## Hit states

`applyHit(flags, impactSpeed, other)`:

* 1/2/4/8 car-to-car bumps (side/rear/front; `COLLISION_HIT_FLAGS` pairs), 16 hard crash into the wall (`isWallCrashed`,
  1 s, `crashSpinAnim`), 32/64/128 wall bumps (speed -4 %, 0.8 s), 256 stun (speed 0), 512/1024/2048/4096 other reactions,
  16384 spin-out. A hit sets `hitState` + `hitStateTimer`; the kart sprite then plays `aiHitSpinFrames`/`playerHitSpinFrames`.
* `powerState` (set by `setPowerState(state, time)`): 1 invulnerable, 4 ghost (translucent, no collisions), 32 All-Star
  (130 % top speed, invulnerable), 64 slowed (accel halved), 128 pre-slow, 256 stunned, 1024 bubble shield, 2048 speed boost
  (115 % speed). States 1/4/32/1024 block 256/512 hits.

## Rings and boost

`ringCount` rings (max 10; +1 small ring, +10 big ring marker) are collected from the road (`collectRing`, bitmask
`Cls_i.ab_q[segment]`). In normal races the speed button spends them for a 2048 boost of `9830 * mult * rings / 10` time units
(~2.4 s per 10 rings). Hits drop them (`loseRings`). In the ring-limited mode (`Cls_i.i_cg == 2`) the cap is `Cls_i.i_ch`.

## Items

Item boxes (`collectItemBox`, bitmask `Cls_i.ab_p[segment]`) start a 2 s roulette: `itemRouletteTimer`; `heldItem` cycles 0..8 and
the result is rolled with `ItemTables.ITEM_ROLL_WEIGHTS[isAi][min(rank,3)]` (percent weights; leaders get mostly 0/1/2/3..., the back of
the pack gets boost 40 %, homing 30..40 % and All-Star 30 %), or preset by the box (`forcedNextItem`). `itemUsesLeft` = `ITEM_PARAMS[characterType][item][0]`.
`useItem` effects (item index = HUD frame; effect names are descriptive, the original names are unknown):

| item | effect |
|---|---|
| 0 | straight projectile: arm trailing item (kind 3) then `fireTrailingItem` -> `spawnProjectile(0)`, sprite 33, 5 s life |
| 1 | invulnerable `powerState` 1 (flashing) for 18432 * mult |
| 2 | speed boost: `powerState` 2048 + `boostTimer`, speed x1.15 |
| 3 | homing projectile (kind 4, sprite 34), targets the racer ahead (or behind when fired backward) |
| 4 | bubble shield (`powerState` 1024), animation `drawShieldBubble`, absorbs projectiles and area attacks (`absorbIncomingProjectiles`) |
| 5 | area attack: effect sprite 30 then every other racer (not characterType 2) gets stunned; the player is only affected in about 1 of 9 cases (random check in `applyPowerStateToAcceleration`) |
| 6 | second projectile type (kind 5, sprite 35, 10 s life, bounces/follows the road heading) |
| 7 | ghost: effect 31, speed x1.05, then `powerState` 4 |
| 8 | **All-Star** (character specific icon, `ALL_STAR_ICON_FRAMES`): `powerState` 32, 130 % top speed, ghost-like invulnerable, 4.8 s * mult, animation phases `allStarAnimPhase` |

Only one of the 0/3/6 projectiles can be armed per press: `armTrailingItem` sets `trailingItemKind` 3/4/5 and
`trailingItemCount`; the armed items are drawn trailing the kart (`drawTrailingItems`) and the next use fires them.
A backward shot (`projectileDirection` 1, `isAimingBackward` / rear aim, `rearAimTargetId`) targets `getRankBehind()`.
Projectiles use the same class: they have `projectileOwnerId`, `projectileTargetId`, `itemRouletteTimer` as lifetime,
`moveProjectile` (straight, homing or bouncing) and collide through `testRacerCollision`.

## Rendering

`projectToScreen(slot)` maps (segment, progress, lateral) through the road projection tables of `Cls_i` into
`screenX/screenY/shadowScreenY/spriteScale` (scale = 750 / projected depth, fixed point). The kart sprite frame comes from
the steering lean `steerLean` (-4..4, frame 5 + lean) and, for others, from the relative view angle
(`SPRITE_STRAIGHT_VIEW_ANGLE` 12 deg). Dust puffs (`updateDustPuffs`, 8 slots), skid marks, drift sparks (`sparkSprite`), the
shield bubble, trailing items and the target-lock marker are drawn on top (`drawEffects`, `drawDustAndSkidEffects`).

## Open questions

* `maybe*` fields: `z_b`, `z_o`, `i_au`, `i_X`, `i_af`, `i_aO`, `i_aZ`, `i_g`, `z_w`, `z_x` and the exact role of `or_b`/`or_f`.
* `RacerTuning.TOP_GEAR_STEER_SPEED_FACTOR` is 9.9 (40550 fixed) - almost certainly a typo for 0.99 in the original source; kept as is.
* The unit of `gearAccelResistance` (default 5000) and the exact meaning of the per-race random factors (`Cls_i.i_eW`, 15..40)
  are not confirmed.
* `Cls_u.i_bx` (AI catch-up minimum speed) is never assigned in this class: `Cls_i` writes a field of the same name instead
  (probably a ProGuard merge); check the original behaviour before reimplementing.
