#!/usr/bin/env bash
# Temporary helper: boots the real Fabric client under Xvfb + Mesa llvmpipe, joins a
# generated singleplayer world with QuickPlay, and captures the X11 framebuffer.
# It is driven by .github/workflows/live-capture.yml and removed after the captures land.

set -x
set -o pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
cd "$ROOT"
CAP="$ROOT/captures"
RUN="$ROOT/run"
WG=/tmp/aqua-worldgen

mkdir -p "$CAP" "$RUN/saves" "$RUN/config/aquamarine2"
exec > >(tee -a "$CAP/script.log") 2>&1
echo "=== capture start $(date -u) ==="
echo "ROOT=$ROOT DISPLAY=${DISPLAY:-unset}"

export LIBGL_ALWAYS_SOFTWARE=1
export GALLIUM_DRIVER=llvmpipe
export MESA_LOADER_DRIVER_OVERRIDE=llvmpipe
export MESA_GL_VERSION_OVERRIDE=4.5
export MESA_GLSL_VERSION_OVERRIDE=450
export LP_NUM_THREADS=4
export XDG_RUNTIME_DIR=/tmp/aqua-xdg
mkdir -p "$XDG_RUNTIME_DIR"

# Keep GLFW on the X11 display we are capturing. Fabric Loom 1.19 also wraps
# client runs in its own `xvfb-run --auto-servernum` whenever CI=true; that second
# X server is invisible to `import`, so the Gradle launch below explicitly unsets CI.
unset WAYLAND_DISPLAY
export XDG_SESSION_TYPE=x11
export GDK_BACKEND=x11
export SDL_VIDEODRIVER=x11
export QT_QPA_PLATFORM=xcb

GAME_PID=""
OB_PID=""
SERVER_PID=""
WID=""
WID_DEC=""

cleanup() {
    echo "=== cleanup $(date -u) ==="
    pkill -f 'net.fabricmc.devlaunchinjector.Main' 2>/dev/null || true
    pkill -f 'net.minecraft.client.main.Main' 2>/dev/null || true
    if [ -n "$GAME_PID" ]; then
        kill "$GAME_PID" 2>/dev/null || true
        wait "$GAME_PID" 2>/dev/null || true
    fi
    if [ -n "$OB_PID" ]; then
        kill "$OB_PID" 2>/dev/null || true
    fi
    ./gradlew --stop >/dev/null 2>&1 || true
    echo "=== capture end $(date -u) ==="
}
trap cleanup EXIT INT TERM

find_window() {
    local id=""
    id="$(wmctrl -l 2>/dev/null | awk '/Minecraft|Aquamarine|GLFW/ {print $1; exit}')"
    if [ -z "$id" ]; then
        id="$(xdotool search --onlyvisible --name '(Minecraft|Aquamarine|GLFW)' 2>/dev/null | tail -n 1 || true)"
        if [ -n "$id" ]; then id="$(printf '0x%08x' "$id")"; fi
    fi
    if [ -z "$id" ]; then
        id="$(xdotool search --onlyvisible --class '(Minecraft|Aquamarine|GLFW)' 2>/dev/null | tail -n 1 || true)"
        if [ -n "$id" ]; then id="$(printf '0x%08x' "$id")"; fi
    fi
    if [ -z "$id" ]; then
        id="$(xwininfo -root -tree 2>/dev/null | awk '
            /^ +0x[0-9a-f]+ / {
                for (i = 1; i <= NF; i++) {
                    if ($i ~ /^[0-9]+x[0-9]+[+-]/) {
                        split($i, a, /[x+-]/)
                        if (a[1] >= 800 && a[2] >= 600) print $1
                    }
                }
            }' | tail -n 1 || true)"
    fi
    echo "$id"
}

shot() {
    local name="$1"
    xdotool mousemove 1279 719 2>/dev/null || true
    sleep 2
    echo "shot $name WID=${WID:-none}"
    if [ -n "$WID" ]; then
        import -display "$DISPLAY" -window "$WID" -silent "$CAP/$name.png" || \
            import -display "$DISPLAY" -window root -silent "$CAP/$name.png" || true
        import -display "$DISPLAY" -window root -silent "$CAP/${name}_root.png" || true
    else
        import -display "$DISPLAY" -window root -silent "$CAP/$name.png" || true
    fi
    ls -l "$CAP/$name.png" "$CAP/${name}_root.png" 2>&1 || true
}

diagnostics() {
    {
        echo "=== diagnostics $(date -u) ==="
        echo "DISPLAY=$DISPLAY XAUTHORITY=${XAUTHORITY:-unset} WAYLAND_DISPLAY=${WAYLAND_DISPLAY:-unset} XDG_SESSION_TYPE=${XDG_SESSION_TYPE:-unset}"
        echo "JAVA_TOOL_OPTIONS=${JAVA_TOOL_OPTIONS:-unset}"
        echo "=== env ==="
        env | grep -E 'DISPLAY|XAUTH|WAYLAND|XDG|GLFW|LWJGL|JAVA_TOOL|CI' || true
        echo "=== X sockets ==="
        ls -la /tmp/.X11-unix 2>&1
        echo "=== X servers ==="
        ps -ef | grep -E '[X]vfb|[X]org|[X]wayland' || true
        echo "=== gradle xvfb policy ==="
        grep -E 'Using XVFB|BUILD FAILED|BUILD SUCCESSFUL|quickPlaySingleplayer' "$CAP/gradle.log" 2>/dev/null | tail -n 20 || true
        echo "=== java processes ==="
        ps -ef | grep -E '[d]evlaunchinjector|[n]et.minecraft.client.main.Main|[G]radleDaemon' || true
        echo "=== java process env ==="
        for p in $(pgrep -f 'devlaunchinjector.Main' || true); do
            echo "--- pid $p"
            tr '\0' '\n' < "/proc/$p/environ" 2>/dev/null | grep -E 'DISPLAY|XAUTH|WAYLAND|XDG|GLFW|LWJGL|JAVA_TOOL|CI' || true
            tr '\0' ' ' < "/proc/$p/cmdline" 2>/dev/null | cut -c1-2000
            echo
        done
        echo "=== all visible windows ==="
        for id in $(xdotool search --onlyvisible --name '.' 2>/dev/null || true); do
            echo "id=$id name=$(xdotool getwindowname "$id" 2>/dev/null || true) geom=$(xdotool getwindowgeometry --shell "$id" 2>/dev/null | tr '\n' ' ')"
        done
        echo "=== wmctrl ==="
        wmctrl -l 2>&1
        echo "=== root tree ==="
        xwininfo -root -tree 2>&1 | head -n 120
    } > "$CAP/diagnostics.txt" 2>&1
}

focus_window() {
    if [ -z "$WID" ]; then
        WID="$(find_window)"
        if [ -n "$WID" ]; then WID_DEC=$((16#${WID#0x})); fi
    fi
    if [ -n "$WID" ]; then
        wmctrl -i -a "$WID" 2>/dev/null || true
        xdotool windowactivate --sync "$WID_DEC" 2>/dev/null || true
        xdotool windowfocus --sync "$WID_DEC" 2>/dev/null || true
        xdotool mousemove 1279 719 2>/dev/null || true
    fi
}

glxinfo -B > "$CAP/glxinfo.txt" 2>&1 || true
xdotool getdisplaygeometry > "$CAP/display.txt" 2>&1 || true

# A tiny window manager gives GLFW a normal focused, decorated window and lets
# wmctrl make it fullscreen so the X11 capture is the game frame only.
openbox --sm-disable > "$CAP/openbox.log" 2>&1 &
OB_PID=$!
sleep 2

# ------------------------------------------------------------------ world
rm -rf "$WG"
mkdir -p "$WG"
cd "$WG"
cat > eula.txt <<'EOF'
eula=true
EOF
cat > server.properties <<'EOF'
level-name=AquaWorld
level-seed=123456789
gamemode=creative
difficulty=peaceful
spawn-monsters=false
generate-structures=true
view-distance=4
simulation-distance=4
max-tick-time=-1
online-mode=false
allow-flight=true
enable-command-block=true
spawn-protection=0
motd=Aqua capture world
EOF

curl -fsSL -o "$WG/version-manifest.json" https://piston-meta.mojang.com/mc/game/version_manifest_v2.json
server_url="$(python3 - "$WG/version-manifest.json" <<'PY'
import json, sys, urllib.request
with open(sys.argv[1], encoding="utf-8") as f:
    data = json.load(f)
version = next(v for v in data["versions"] if v["id"] == "1.21.11")
meta = json.load(urllib.request.urlopen(version["url"]))
print(meta["downloads"]["server"]["url"])
PY
)"
if [ -z "$server_url" ]; then
    echo "Could not resolve the 1.21.11 server jar URL"
    exit 1
fi
curl -fsSL -o server.jar "$server_url"
file server.jar

mkfifo mc.stdin
java -jar server.jar nogui < mc.stdin > "$CAP/server.log" 2>&1 &
SERVER_PID=$!
exec 3> mc.stdin
for i in $(seq 1 90); do
    if grep -q 'Done (' "$CAP/server.log" 2>/dev/null; then break; fi
    if ! kill -0 "$SERVER_PID" 2>/dev/null; then break; fi
    sleep 2
done
sleep 8
echo stop >&3 || true
exec 3>&-
wait "$SERVER_PID" 2>/dev/null || true
kill "$SERVER_PID" 2>/dev/null || true

WORLD_SRC=""
for candidate in "$WG/AquaWorld" "$WG/world"; do
    if [ -f "$candidate/level.dat" ]; then WORLD_SRC="$candidate"; break; fi
done
if [ -z "$WORLD_SRC" ]; then
    echo "World generation failed: no level.dat"
    exit 1
fi
rm -rf "$RUN/saves/AquaWorld"
cp -a "$WORLD_SRC" "$RUN/saves/AquaWorld"

cd "$ROOT"
{
    echo "=== java ==="
    java -version
    echo "=== server jar ==="
    file "$WG/server.jar"
    md5sum "$WG/server.jar"
    echo "=== generated world ==="
    find "$RUN/saves/AquaWorld" -maxdepth 2 -type f -printf '%p %s bytes\n' | sort | head -n 50
} > "$CAP/world-info.txt" 2>&1

# ------------------------------------------------------------------ client config
cat > "$RUN/options.txt" <<'EOF'
lang:ru_ru
guiScale:2
fullscreen:false
overrideWidth:1280
overrideHeight:720
pauseOnLostFocus:false
renderDistance:4
simulationDistance:4
entityDistanceScaling:0.5
particles:0
graphicsMode:1
ao:0
biomeBlendRadius:2
clouds:false
entityShadows:false
maxFps:30
enableVsync:false
gamma:1.0
fov:70
autoJump:false
sneak:false
smoothCamera:false
bobView:true
showSubtitles:false
reducedDebugInfo:false
touchscreen:false
chatVisibility:0
chatOpacity:1.0
mainHand:right
attackIndicator:1
narrator:0
tutorialStep:none
joinedFirstServer:true
EOF

cat > "$RUN/config/aquamarine2/modules.json" <<'EOF'
{
  "Hud": {"enabled": true},
  "Crosshair": {"enabled": true},
  "FullBright": {"enabled": true},
  "Sprint": {"enabled": true},
  "Weather": {"enabled": true},
  "BetterMinecraft": {"enabled": true},
  "AutoTotem": {"enabled": true},
  "NoFall": {"enabled": true},
  "ClickGui": {"enabled": false},
  "Interface": {"enabled": true}
}
EOF

# ------------------------------------------------------------------ launch
# `env -u CI` is essential: with CI set, Loom starts a second Xvfb and the game
# window never appears on the display that ImageMagick captures.
env -u CI ./gradlew runClient --no-daemon --console=plain \
    --args="--quickPlaySingleplayer AquaWorld --width 1280 --height 720" \
    > "$CAP/gradle.log" 2>&1 &
GAME_PID=$!

for i in $(seq 1 60); do
    if grep -q 'BUILD FAILED' "$CAP/gradle.log" 2>/dev/null; then
        echo "Gradle build failed; aborting capture"
        exit 1
    fi
    wmctrl -l > "$CAP/wmctrl.txt" 2>&1 || true
    WID="$(find_window)"
    if [ -n "$WID" ]; then break; fi
    if ! kill -0 "$GAME_PID" 2>/dev/null; then break; fi
    sleep 5
done
diagnostics

if [ -n "$WID" ]; then
    WID_DEC=$((16#${WID#0x}))
    wmctrl -i -r "$WID" -b add,fullscreen 2>/dev/null || true
    wmctrl -i -r "$WID" -b add,maximized_vert,maximized_horz 2>/dev/null || true
    focus_window
fi

{
    echo "=== display ==="
    echo "DISPLAY=$DISPLAY"
    xdotool getdisplaygeometry 2>&1
    echo "=== openbox ==="
    pgrep -a openbox 2>&1
    cat "$CAP/openbox.log" 2>&1
    echo "=== wmctrl ==="
    wmctrl -l 2>&1
    echo "=== xdotool search ==="
    xdotool search --onlyvisible --name 'Minecraft' 2>&1
    xdotool search --onlyvisible --class 'GLFW' 2>&1
    echo "=== xwininfo root tree ==="
    xwininfo -root -tree 2>&1 | head -n 80
    echo "=== active window ==="
    xprop -root _NET_ACTIVE_WINDOW 2>&1
    xdotool getactivewindow getwindowname 2>&1
    echo "=== chosen window ==="
    echo "WID=$WID WID_DEC=$WID_DEC"
    if [ -n "$WID" ]; then
        xprop -id "$WID" WM_NAME WM_CLASS 2>&1
        xdotool getwindowgeometry --shell "$WID_DEC" 2>&1
    fi
} > "$CAP/window-info.txt" 2>&1

focus_window
shot startup_1

for i in $(seq 1 90); do
    if grep -qE 'присоединился к игре|joined the game|Time elapsed:' "$CAP/gradle.log" 2>/dev/null; then break; fi
    if grep -q 'BUILD FAILED' "$CAP/gradle.log" 2>/dev/null; then break; fi
    if ! kill -0 "$GAME_PID" 2>/dev/null; then break; fi
    sleep 5
done
sleep 25
diagnostics

focus_window
shot startup_2
sleep 6
focus_window
shot hud_1
sleep 6
focus_window
shot hud_2
sleep 6
focus_window
shot hud_3

# The HUD editor is drawn while the chat screen is open.
focus_window
xdotool key --clearmodifiers t 2>/dev/null || true
sleep 4
shot hud_editor_1
xdotool key --clearmodifiers Return 2>/dev/null || true
sleep 2

focus_window
xdotool key --clearmodifiers Shift_R 2>/dev/null || true
sleep 6
shot clickgui_1
sleep 6
shot clickgui_2
sleep 6
xdotool mousemove 520 320 2>/dev/null || true
sleep 2
shot clickgui_hover

echo "=== captured files ==="
ls -l "$CAP"/*.png 2>&1 || true
