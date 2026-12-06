# Aquamarine

A clean Fabric client for **Minecraft 1.21.11** (Java 21) with a fully custom
core-profile OpenGL renderer — no vanilla GUI rendering, no fixed-function GL.

## Features

- **Custom renderer** — VAO/VBO + GLSL 150 shaders (1.21.11 runs on OpenGL 3.2 core,
  so everything is drawn with modern pipelines: SDF rounded rects, textured quads,
  additive neon waves).
- **Kawase dual blur** — real framebuffer blur behind every panel (down/up passes).
- **ClickGUI** — draggable + resizable window (bottom-right triangle grip,
  double-click to re-center), spring open/close animation, page transitions,
  bottom-center icon dock with glow buttons, neon wave connectors.
- **Pages** — Modules (HUD / Visual / Client, search, expandable settings:
  toggles, sliders, modes, colors, keybinds), Themes, Settings.
- **50 themes** + a custom theme editor (name, accent/panel colors, glow,
  wave speed, radius, blur, shadow) with persistence.
- **HUD** — animated Island (rolling FPS digits), Watermark, Info (FPS/ping/coords/
  time/session), custom Scoreboard, slide-in Notifications, Keystrokes with CPS,
  Armor HUD, Target HUD. Every element has anchor + offset + scale settings.
- **Fonts** — Inter (main) + Montserrat SemiBold/ExtraBold, baked at runtime with
  stb_truetype (4x supersampling, Cyrillic, tabular numbers — no jitter).
- **Config** — JSON in `config/aquamarine2/config.json`, autosave.

## Controls

- **Right Shift** — open/close ClickGUI (rebindable in Client → ClickGUI → Keybind).
- Drag the header to move the window, drag the bottom-right triangle to resize,
  double-click it to center. ESC closes.

## Build

```bash
./gradlew build
```

Jar lands in `build/libs/`. Put it next to Fabric API in `mods/` and launch.

## Branch

```bash
git fetch origin && git checkout arena/37eb2ecc-aquamarine2
```
