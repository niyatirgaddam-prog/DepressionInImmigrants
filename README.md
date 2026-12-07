# Between Worlds

A Java Swing educational visual-novel game about depression awareness in immigrant communities.

## Run in VS Code

1. Open this folder in VS Code.
2. Open `src/GameApp.java`.
3. Press `F5`, or run **Terminal > Run Task > Run Java Game**.

You can also run from a terminal:

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21
export PATH="$JAVA_HOME/bin:$PATH"
mkdir -p out
javac -d out src/*.java
java -cp out GameApp
```

## Project Files

- `src/GameApp.java` - Swing screens, navigation, score tracking, progress, animation, and placeholder illustrations.
- `src/GameData.java` - Character profiles and all 20 reusable scenarios.
- `.vscode/tasks.json` - VS Code build and run tasks.
- `.vscode/settings.json` - Java 21 project configuration.
- `assets/` - Place replacement image files here.

## Edit Characters and Scenarios

Open `src/GameData.java`.

- Change `FIRST_PROFILE` or `SECOND_PROFILE` to edit names, ages, origins, backgrounds, introductions, or portraits' source profile settings.
- Each scenario is a `new Scenario(...)` entry in `FIRST_SCENARIOS` or `SECOND_SCENARIOS`.
- The constructor order is: title, setting, narration, thought, risk question, risk choices, correct risk index, risk feedback, protective question, protective choices, correct protective index, protective feedback.
- Array indexes start at `0`, so a correct answer of `0` means the first choice and `1` means the second choice.

## Replace Illustrations

The current portrait and setting artwork is drawn in code, so the game works without external image files.

To use PNG or JPG artwork later:

1. Place files in `assets/`, for example `assets/marisol.png` or `assets/school.png`.
2. Load them with `ImageIO.read(new File(...))` in `drawPortrait` or `drawSetting` in `GameApp.java`.
3. Keep names and paths consistent and add the assets to the project folder.
# DepressionInImmigrants
