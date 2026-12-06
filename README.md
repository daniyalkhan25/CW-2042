# COMP 2042 Snake Game - Daniyal Khan 20806299
## Github
https://github.com/daniyalkhan25/CW-2042

## Compilation Instructions
**Requirements:** JDK 25 (JavaFX 25 is downloaded automatically by Maven). No IDE is needed.

1. Clone the repository:
   ```
   git clone https://github.com/daniyalkhan25/CW-2042.git
   cd CW-2042
   ```
2. Run the game:
   ```
   ./mvnw javafx:run
   ```
3. Run the unit tests:
   ```
   ./mvnw test
   ```
4. Generate the Javadoc (output in `target/reports/apidocs`):
   ```
   ./mvnw javadoc:javadoc
   ```
The Maven Wrapper (`./mvnw`) downloads the right Maven version, so Maven does not need to be installed. Developed in VS Code on macOS.

**Controls:** arrow keys to move, P to pause, Tab to restart, + / - for fullscreen, Esc to leave fullscreen or go back to the menu.

## Implemented and Working Properly

### New features
- **Four themed levels (Meadow, Beach, Desert, Ice).** Each level has its own wall layout, colour theme, decorations, coin target and speed bonus. Reaching the target moves you to the next level with a "LEVEL N" banner; finishing Ice wins the game. Levels are defined as data in `Level.createLevels()`, so adding a level needs no new game logic.
- **Double points power-up.** A new purple coin doubles all points for 40 moves. The timer counts moves, so pausing also pauses it. The time left is shown as `x2 (moves)`.
- **Combo streak.** Eating the next coin within 30 moves raises a multiplier (x2, x3, up to x4); taking too long loses it. It stacks with double points (up to x8) and a gold "COMBO xN!" pop appears when it goes up.
- **New main menu.** Meadow-style background, a 3D "SNAKE" title, a live preview of the chosen skin, and selectors for skin, difficulty and power-ups (these were hard-coded before), plus Start and Quit buttons.
- **Snake skins.** Five skins (Classic, Gold, Ice, Lava, Ghost) made by recolouring the original sprites with a `ColorAdjust`. The chosen skin is kept on every level and after a restart.
- **Visual polish.** Darker palettes per level, rounded walls (water waves on Beach), and pixel-art decorations (flowers, starfish, cacti, snowflakes) placed with a seeded random so they stay in place.
- **Obstacle collision sound.** A crash sound plays when the snake hits a wall or obstacle.
- **Speed rebalance.** Easy 6.5, Normal 7.5, Hard 11 moves per second (Easy used to be the same speed as Normal), with smaller level and Rainbow coin bonuses.

### Refactoring
- **MVC packages:** classes split from one package into `model`, `view` and `controller`.
- **Factory pattern:** `CoinFactory` picks and creates coins, replacing a long if/else chain in `GameController`.
- **`Direction` enum:** replaces `char` directions and raw key codes, and removes four copied cases from `Snake.move()`.
- **`KeyQueue`:** buffers up to two key presses so fast turns are not lost.
- **Bonus classes:** `DoublePoints` and `Combo` share the same shape (`tick`, `getMultiplier`, `reset`); `Game.addPoints()` is the one place points are worked out.
- **Dead code removed:** unused methods, fields, imports, images and font.
- **Javadoc** on every class and on all non-obvious methods.

## Implemented but Not Working Properly
- When the snake dies it is drawn one step back from what it hit, so it can look like it died just before touching it.
- `GameView` reads the static `GameController.key` and `lastKey` to draw corners, so the view depends on the controller. It works but is not clean MVC.

## Features Not Implemented
- **Scoreboard / high scores:** planned but dropped to spend the time on gameplay features and testing.
- **Background music and mute:** dropped because no suitable licence-free music was found in time, and JavaFX cannot play `.ogg` files.
- **Future ideas:** portals, moving obstacles, time-attack mode, an AI rival snake, two-player mode.

## Bug fixes
| # | Bug | Fix | Where |
|---|-----|-----|-------|
| 1 | Rainbow coin never spawned (two `ran == 1` checks) | Second check changed to `ran == 2` | `GameController.newCoin()` |
| 2 | Snake could reverse from Up to Down and kill itself | Added the missing Up check | `GameController.valKey()` |
| 3 | Game kept running after the board was full | Stops the game loop and shows the win message | `GameController` (game loop) |
| 4 | Win target was off by one when obstacles were added, so the game could not be won | Subtract the exact number of obstacles | `Game.decMaxScore()` |
| 5 | Restarting kept the lowered win target | Reset `maxScore` on restart | `Game.resetScore()` |
| 6 | Obstacles could appear off the grid and never in column 0 | Removed the `+ 1` from the x position | `Obstacle.newObstacles()` |
| 7 | Two obstacles could stack on one square | Re-pick if a square already has an obstacle | `Obstacle.newObstacles()` |
| 8 | Obstacles could spawn right in front of the snake | Keep a 3-square safe zone around the head | `Obstacle.newObstacles()` |
| 9 | Wrapping round the edge ignored obstacles | Check obstacles after wrapping | `Snake.move()` |
| 10 | The last direction carried into the next game | Reset the static direction when a game starts | `GameController` constructor |
| 11 | Old game timelines kept running after going back to the menu | Stop the game loop on Esc | `GameController.handle()` |
| 12 | Game loop kept running after Game Over | Stop the game loop when the snake dies | `GameController` (game loop) |
| 13 | Pause restarted the timeline and was not a toggle | P now pauses and resumes | `GameController.handle()` |
| 14 | Fast key presses were dropped | Added `KeyQueue` to buffer up to two turns | `KeyQueue`, `GameController` |
| 15 | An unknown difficulty gave speed 0, so the snake never moved | Fall back to Normal | `Game` constructor |
| 16 | The fullscreen key (+) could not be pressed on keyboards without a + key | The = key now also turns on fullscreen | `GameController.handle()` |
| 17 | Snake was scaled twice in fullscreen | Scale it once when drawing | `GameView` |
| 18 | Esc in fullscreen both left fullscreen and quit to the menu | First Esc leaves fullscreen, second goes to the menu | `GameController.handle()` |
| 19 | Turn sprites were not cleared on restart | Clear the turn array on restart | `GameView.clearTurns()` |
| 20 | Tail faced the wrong way after wrapping | Treat a jump across the board as a one-step move | `GameView.drawBody()` |
| 21 | Snake grew by one when it died | Remove the extra segment on death | `Snake.move()` |
| 22 | Turn array was sized from the menu's constants, not the game board | Size it from the `Game` width and height | `GameView` |
| 23 | Labels switched to Arial when resized | Keep the pixel font when changing the label size | `GameController`, `styling.css` |
| 24 | Coin sound never played | Load `coinSound.wav` as an `AudioClip` and play it on a coin | `GameController.powerCoin()` |
| 25 | Unused methods, fields and parameters | Removed | Several classes |
| 26 | Unused images and font in resources | Removed | `resources/views` |
| 27 | Created its own `Stage` instead of using JavaFX's; crashed with a null root if the menu failed to load | Use the primary `Stage` and show an error alert | `Main`, `ViewManager` |
| 28 | `./mvnw` download URL was broken | Fixed the wrapper URL and made `mvnw` executable | `.mvn/wrapper` |
| 29 | `pom.xml` targeted Java 21 but JavaFX 25 needs 23+ | Set the release to 25 | `pom.xml` |
| 30 | No JUnit dependency, so no tests could run | Added JUnit 5 and Surefire | `pom.xml` |

## New Java Classes
| Class | Package | Purpose |
|-------|---------|---------|
| `Level` | model | One level's name, coin target, speed bonus, walls and `Theme`. `createLevels()` builds all four. |
| `DoublePoints` | model | Double points power-up timer and multiplier. |
| `Combo` | model | Combo streak timer and multiplier (x1 to x4). |
| `DoubleCoin` | model | Purple coin that starts double points. |
| `CoinFactory` | model | Factory pattern: picks the next coin type and builds it. |
| `Direction` | model | Enum for UP/DOWN/LEFT/RIGHT with step, sprite angle and `isOpposite()`. |
| `KeyQueue` | model | Buffers up to two valid turns between moves. |
| `Skin` | model | Enum of five snake skins, each turned into a `ColorAdjust`. |
| `MenuView` | view | Draws the new menu: background, title and skin preview. |

## Modified Java Classes
| Class | Main changes |
|-------|--------------|
| `Game` | Moved to `model`; holds the levels, double points, combo and skin; `addPoints()` applies both multipliers; difficulty fallback. |
| `GameController` | Moved to `controller`; uses `KeyQueue`, `CoinFactory` and `Direction`; level-up, bonuses, combo pop and wall-hit sound; loop stops on win, game over and Esc. |
| `GameView` | Moved to `view`; themed floors, decorations, rounded walls and water; level banner, combo pop and new HUD; fullscreen scaling fixed. |
| `MainMenuController` | Moved to `controller`; skin, difficulty and power-up selectors and a Quit button; builds the game with the chosen options. |
| `Snake` | Moved to `model`; uses `Direction`; obstacle check after wrapping; no growth on death; `hitObstacle()` and `setSkin()`. |
| `Obstacle` | Moved to `model`; fixed spawn position, no stacking, safe zone; `addAll()` for level walls. |
| `Coin` and subclasses | Moved to `model`; created by `CoinFactory`. |
| `ViewManager` | Moved to `view`; uses the primary `Stage`; shows an error if the menu fails to load. |
| `Main` | Passes the primary `Stage` to `ViewManager`. |

### Testing
- **JUnit 5** with the Maven Surefire plugin. Run with `./mvnw test`. **285 tests, all passing.**
- **Test classes:** `GameTest`, `GameDifficultyTest`, `GameLevelTest`, `GameComboTest`, `LevelTest`, `DoublePointsTest`, `ComboTest`, `CoinFactoryTest`, `SkinTest`, `SnakeTest`, `ObstacleTest`, `KeyQueueTest`, `DirectionTest`.
- **Boundary value testing** (Lecture 06): `GameTest` checks one point below the win target and exactly at it; `DoublePointsTest` checks the move before and the move the timer ends.
- **Repeated tests:** obstacle placement is random, so `ObstacleTest` runs each check 50 times.
- **Regression tests:** tests confirm existing behaviour (wrapping, wall deaths, not spawning on the snake) still works after the fixes.

## Unexpected Problems
- **VS Code showed stale errors** because its Java compiler only sees saved files; saving and running `./mvnw clean test` fixed it.
- **JavaFX cannot play `.ogg` audio**, so the crash sound had to be a `.wav` file.
- **Tests that create sprites need JavaFX running.** `Snake` and `Coin` load images, so the tests start the JavaFX platform once in a helper.
- **Balancing:** the combo window started at 15 moves and was too hard on a 22x16 board, so it was raised to 30; speeds were lowered after playtesting.
- **Score vs coin count:** `score` (coins eaten) drives levels and winning, while `scorePoints` is what the player sees, so bonuses only multiply `scorePoints` to keep levels finishable.

## Assets and Credits
- Snake, coin and logo sprites and `coinSound.wav`: from the original COMP2042 project.
- - `wallHit.wav`: Impact Sounds by Kenney (kenney.nl), CC0 licence
- Purple double-points coin: made by recolouring the original red coin.
- AI assistance (Claude) was used for guidance, code suggestions, and drafting documentation and the class diagram; see the AI Use Declaration.