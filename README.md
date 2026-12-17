# FC1 — Flonker Client 1

**Description:** Flonker client 1 has been unleashed...

A client-side Minecraft Forge 1.8.9 mod project.

## Build on GitHub

1. Create a GitHub repository and upload the contents of this folder.
2. Open the **Actions** tab.
3. Run **Build FC1 (Forge 1.8.9)** (or push a commit).
4. Open the completed workflow run.
5. Download the `FC1-forge-1.8.9` artifact.
6. Extract it and put `FC1-1.0.0.jar` in your Forge 1.8.9 `mods` folder.

The workflow uses Java 8 and Gradle 2.7, matching the legacy ForgeGradle 2.1 toolchain.

## Current implementation

- Keystrokes HUD (WASD and mouse buttons)
- CPS counters
- FPS counter
- Toggle Sprint (default key: R)
- Zoom (default key: C)
- Custom crosshair
- Armor HUD
- FC1 ClickGUI (Right Shift)
- Black/red styling and FC1 branding

## Planned / experimental

Smart Culling is listed as a planned feature, not falsely represented as finished. Correct entity occlusion and particle culling need careful rendering integration and device testing. The initial project does not claim those systems are implemented yet.

OptiFine is **not bundled**. Install a compatible OptiFine build separately alongside Forge. Compatibility is not guaranteed until tested with the exact OptiFine build and renderer.

## Device testing

Target test setup: Zalith Launcher, Android, POCO M4 Pro 5G, Forge 1.8.9, Panfrost. This project is Java code; it must be built first, then tested in the actual launcher. Performance and renderer compatibility cannot be guaranteed without device testing.

## Notes

This is a Forge mod, not a standalone launcher/client. It does not include Minecraft or OptiFine.
