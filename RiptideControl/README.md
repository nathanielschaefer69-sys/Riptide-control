# Riptide Control — Fabric 1.21.11

A server-side Fabric mod that blocks Riptide trident movement by default. Server operators (permission level 2+) can enable or disable it with commands.

## Commands

- `/riptide allow` — enable Riptide server-wide.
- `/riptide deny` — disable Riptide server-wide.
- `/riptide status` — show the current setting.

Only operators with permission level 2 or higher can use these commands. Riptide starts disabled after every server restart.

## What it does

The mod cancels server-side Riptide activation. It does not remove the enchantment from existing items or prevent players from obtaining the enchantment; enchanted tridents simply cannot launch players while Riptide is disabled.

## Build without installing Java or Gradle on your PC (GitHub Actions)

1. Sign in to GitHub and create a **new, public or private repository**.
2. Upload the contents of this project folder to the repository (make sure the `.github/workflows/build.yml` file is included).
3. Open the repository's **Actions** tab.
4. Select **Build Riptide Control** on the left.
5. Click **Run workflow**, then click the green **Run workflow** button.
6. Wait for the workflow to finish with a green check mark.
7. Open the completed workflow run. Scroll to **Artifacts** and download `RiptideControl-Fabric-1.21.11`.
8. Extract the downloaded artifact ZIP. It contains `riptide-control-1.0.0.jar`.
9. Upload that JAR to your PebbleHost server's `mods` folder and restart the server.

GitHub Actions installs Java 21 and Gradle on its own runner. Nothing needs to be installed on your Windows computer.

## Local build (optional)

Requirements: Java 21 and Gradle. Run `gradle build`; the JAR will be in `build/libs/`.

## Server requirements

- Minecraft 1.21.11
- Fabric Loader 0.19.3 or newer
- Fabric API for Minecraft 1.21.11
- Java 21

Players do not need the mod installed on their clients.
