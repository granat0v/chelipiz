#!/usr/bin/env bash
# Boots the Fabric client under Xvfb + Mesa llvmpipe, joins a generated creative
# singleplayer world via QuickPlay, and captures screenshots into ./captures/.

set -x
set -o pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
cd "$ROOT"
CAP="$ROOT/captures"
RUN="$ROOT/run"
WG=/tmp/aqua-worldgen

mkdir -p "$CAP" "$RUN/saves" "$RUN/config/zombie"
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

# Keep GLFW on the Xvfb display we are capturing (Loom spawns a nested Xvfb when CI=true).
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
    gradle --stop >/dev/null 2>&1 || true
    echo "=== capture end $(date -u) ==="
}
trap cleanup EXIT INT TERM

find_window() {
    local id=""
    id="$(wmctrl -l 2>/dev/null | awk '/Minecraft|Zombie|GLFW/ {print $1; exit}')"
    if [ -z "$id" ]; then
        id="$(xdotool search --onlyvisible --name '(Minecraft|Zombie|GLFW)' 2>/dev/null | tail -n 1 || true)"
        if [ -n "$id" ]; then id="$(printf '0x%08x' "$id")"; fi
    fi
    if [ -z "$id" ]; then
        id="$(xdotool search --onlyvisible --class '(Minecraft|Zombie|GLFW)' 2>/dev/null | tail -n 1 || true)"
        if [ -n "$id" ]; then id="$(printf '0x%08x' "$id")"; fi
    fi
    echo "$id"
}

shot() {
    local name="$1"
    xdotool mousemove 1279 719 2>/dev/null || true
    sleep 2
    fast_shot "$name"
}

fast_shot() {
    local name="$1"
    echo "shot $name WID=${WID:-none}"
    if [ -n "$WID" ]; then
        import -display "$DISPLAY" -window "$WID" -silent "$CAP/$name.png" || \
            import -display "$DISPLAY" -window root -silent "$CAP/$name.png" || true
    else
        import -display "$DISPLAY" -window root -silent "$CAP/$name.png" || true
    fi
    ls -l "$CAP/$name.png" 2>&1 || true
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
    fi
}

glxinfo -B > "$CAP/glxinfo.txt" 2>&1 || true
openbox --sm-disable > "$CAP/openbox.log" 2>&1 &
OB_PID=$!
sleep 2

# ------------------------------------------------------------------ generate world
rm -rf "$WG"
mkdir -p "$WG"
cd "$WG"
echo "eula=true" > eula.txt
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
spawn-protection=0
EOF
if [ "${AQUA_ONLY_BH:-}" = "1" ] || [ "${AQUA_AMBIENCE_SHOWCASE:-}" = "1" ] || [ "${AQUA_ONLY_NEW:-}" = "1" ] || [ "${AQUA_ONLY_SKIES:-}" = "1" ] || [ "${AQUA_ONLY_ATMO:-}" = "1" ] || [ "${AQUA_ONLY_FOGSTYLES:-}" = "1" ] || [ "${AQUA_ONLY_CLICKGUI:-}" = "1" ]; then
    echo 'level-type=minecraft\:flat' >> server.properties
fi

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
test -n "$server_url"
curl -fsSL -o server.jar "$server_url"

mkfifo mc.stdin
java -jar server.jar nogui < mc.stdin > "$CAP/server.log" 2>&1 &
SERVER_PID=$!
exec 3> mc.stdin
for i in $(seq 1 90); do
    if grep -q 'Done (' "$CAP/server.log" 2>/dev/null; then break; fi
    if ! kill -0 "$SERVER_PID" 2>/dev/null; then break; fi
    sleep 2
done
sleep 6
echo stop >&3 || true
exec 3>&-
wait "$SERVER_PID" 2>/dev/null || true

for candidate in "$WG/AquaWorld" "$WG/world"; do
    if [ -f "$candidate/level.dat" ]; then
        rm -rf "$RUN/saves/AquaWorld"
        cp -a "$candidate" "$RUN/saves/AquaWorld"
        break
    fi
done
test -f "$RUN/saves/AquaWorld/level.dat"

cd "$ROOT"

# ------------------------------------------------------------------ client config
cat > "$RUN/options.txt" <<'EOF'
lang:ru_ru
guiScale:2
fullscreen:false
overrideWidth:1280
overrideHeight:720
pauseOnLostFocus:false
renderDistance:4
simulationDistance:5
entityDistanceScaling:0.5
particles:0
graphicsMode:1
ao:0
biomeBlendRadius:2
clouds:false
renderClouds:false
entityShadows:false
maxFps:30
enableVsync:false
gamma:1.0
fov:0.0
tutorialStep:none
joinedFirstServer:true
EOF

if [ -n "${AQUA_MODULES_JSON:-}" ]; then
    printf '%s\n' "$AQUA_MODULES_JSON" > "$RUN/config/zombie/modules.json"
elif [ "${AQUA_ONLY_CLICKGUI:-}" = "1" ]; then
    cat > "$RUN/config/zombie/modules.json" <<'EOF'
{
  "Hud": {"enabled": false},
  "Crosshair": {"enabled": false},
  "FullBright": {"enabled": true},
  "BetterMinecraft": {"enabled": true},
  "TargetEsp": {"enabled": true},
  "Esp": {"enabled": true},
  "BlockEsp": {"enabled": true},
  "SwingAnimation": {"enabled": true},
  "Interface": {"enabled": true}
}
EOF
    # two hidden modules so the folder menu has something to bring back
    printf 'hidden=Trails,Halo\n' > "$RUN/config/zombie/clickgui.properties"
    mkdir -p "$RUN/Zombie/configs"
    printf '%s\n' '{"theme":"Midnight","modules":{}}' > "$RUN/Zombie/configs/PvP.ac"
    printf '%s\n' '{"theme":"Midnight","modules":{}}' > "$RUN/Zombie/configs/Хайп.ac"
elif [ "${AQUA_ONLY_ATMO:-}" = "1" ] || [ "${AQUA_ONLY_FOGSTYLES:-}" = "1" ]; then
    cat > "$RUN/config/zombie/modules.json" <<'EOF'
{
  "Hud": {"enabled": true},
  "Ambience": {
    "enabled": true,
    "settings": {
      "Rain trigger": "Always",
      "Rain amount": 85,
      "Wet weather": "Always",
      "Puddle spread": 62,
      "Snow amount": 85
    }
  },
  "Crosshair": {"enabled": false},
  "FullBright": {"enabled": true},
  "BetterMinecraft": {"enabled": true},
  "ClickGui": {"enabled": false},
  "Interface": {"enabled": true}
}
EOF
elif [ "${AQUA_ONLY_NEW:-}" = "1" ] || [ "${AQUA_ONLY_SKIES:-}" = "1" ]; then
    cat > "$RUN/config/zombie/modules.json" <<'EOF'
{
  "Hud": {"enabled": true},
  "Ambience": {"enabled": true},
  "Crosshair": {"enabled": true},
  "FullBright": {"enabled": true},
  "BetterMinecraft": {"enabled": true},
  "SwingAnimation": {
    "enabled": true,
    "settings": {
      "Swing mode": "Self",
      "Swing speed": 0.35,
      "Swing power": 120
    }
  },
  "CustomHand": {
    "enabled": true,
    "settings": {
      "Hand preset": "Sword 1.8",
      "Shield scale": 0.72,
      "Shield Y": -0.14
    }
  },
  "ClickGui": {"enabled": false},
  "Interface": {"enabled": true}
}
EOF
    cat > "$RUN/config/zombie/hud.json" <<'EOF'
{
  "target": {
    "x": 0.5,
    "y": 0.56,
    "visible": true,
    "settings": {
      "Стиль": "Кольцо HP"
    }
  },
  "lyrics": {
    "x": 0.5,
    "y": 0.78,
    "visible": true,
    "settings": {
      "Режим": "В строчку",
      "Ширина": 300,
      "Размер шрифта": 10.0,
      "Фон": true
    }
  },
  "media": {
    "x": 0.02,
    "y": 0.25,
    "visible": true,
    "settings": {
      "Стиль текста": "Отдельно"
    }
  }
}
EOF
elif [ "${AQUA_AMBIENCE_SHOWCASE:-}" = "1" ]; then
    cat > "$RUN/config/zombie/modules.json" <<'EOF'
{
  "Ambience": {"enabled": true},
  "Hud": {"enabled": true},
  "Crosshair": {"enabled": false},
  "FullBright": {"enabled": false},
  "Weather": {"enabled": false},
  "BetterMinecraft": {"enabled": true},
  "ClickGui": {"enabled": false},
  "Interface": {"enabled": true}
}
EOF
else
    cat > "$RUN/config/zombie/modules.json" <<'EOF'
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
fi

# ------------------------------------------------------------------ launch client
env -u CI gradle clean runClient --no-daemon --console=plain \
    --args="--quickPlaySingleplayer AquaWorld --width 1280 --height 720" \
    > "$CAP/gradle.log" 2>&1 &
GAME_PID=$!

for i in $(seq 1 90); do
    if grep -q 'BUILD FAILED' "$CAP/gradle.log" 2>/dev/null; then
        echo "Gradle build failed; aborting capture"
        exit 1
    fi
    WID="$(find_window)"
    if [ -n "$WID" ]; then break; fi
    if ! kill -0 "$GAME_PID" 2>/dev/null; then break; fi
    sleep 5
done

if [ -n "$WID" ]; then
    WID_DEC=$((16#${WID#0x}))
    wmctrl -i -r "$WID" -b add,fullscreen 2>/dev/null || true
    wmctrl -i -r "$WID" -b add,maximized_vert,maximized_horz 2>/dev/null || true
    focus_window
    sleep 2
    shot splash_vanilla
fi

for i in $(seq 1 90); do
    if grep -qE 'присоединился к игре|joined the game|Time elapsed:' "$CAP/gradle.log" 2>/dev/null; then break; fi
    if grep -q 'BUILD FAILED' "$CAP/gradle.log" 2>/dev/null; then break; fi
    if ! kill -0 "$GAME_PID" 2>/dev/null; then break; fi
    sleep 5
done
sleep 20

focus_window
shot hud_ingame

if [ "${AQUA_ONLY_CLICKGUI:-}" = "1" ]; then
    echo "=== Running ClickGUI «Папки» showcase ==="
    focus_window
    # Window 1280x720 with guiScale 2 gives uiScale 1.25 (logical field 1024x576): one logical unit
    # is 1.25 X11 pixels. The window is 660x504 at logical x=182, y=36 -> X11 (228, 45), ending at
    # X11 (1053, 675). Top bar logical y 36..82 (X11 45..103): search field at logical x 599..795
    # (X11 749..994), gear at logical x 804..832 (X11 1005..1040, centre 1022); both sit at logical
    # y 45..73 (X11 56..91), so the click lands in the middle at X11 y 73.
    # Tabs strip X11 y 103..150: Бой 240..330, Движение 331..460, Визуал 462..569 (centre 515),
    # Игрок 570..670, Клиент 671..778.
    # Cards: three columns from logical x 192, 206.67x96 with an 8 gap -> X11 columns start at
    # 240 / 511 / 781, rows at X11 y 144 and 278 (204 high centre is the first row).
    # Screen (1024x576 logical) centre: X11 (640, 360).
    open_clickgui() {
        # every scene below closes exactly the layer it opened with one Esc, so the screen is
        # always shut here and right Shift opens a fresh one
        xdotool key --clearmodifiers Shift_R 2>/dev/null || true
        sleep 2.4
    }
    esc() {
        xdotool key --clearmodifiers Escape 2>/dev/null || true
        sleep 0.9
    }
    # X11 = logical * 1.25 (1280x720 window, guiScale 2 -> logical field 1024x576).
    # Columns (X11): Search 13..178, Combat 191..395, Movement 409..613, Visuals 627..831,
    # Player 845..1049, Client 1063..1267. Title bars sit at X11 y 30..62 (centre 46);
    # rows begin at X11 y 80: first row centre 80, then every 25 pixels (20 logical).
    # Visuals rows: 1 ESP (80), 2 Tags (105), 3 Zoom (130), 4 Chams (155), 5 Drops (180),
    # 6 Glint (205). Player rows: 1 Refill (80), 2 Replay (105), 3 Sounds (130).
    # The settings gear sits at the right of the Client title: X11 (1248, 46).
    # Search field: X11 (95, 82).
    col_combat=293 col_move=511 col_visuals=729 col_player=947 col_client=1165
    row1=80 row2=105 row3=130 row4=155
    # --- 1. the columns themselves: pointer rests on a row so the hint line above is in frame
    open_clickgui
    xdotool mousemove --sync $col_visuals $row3 2>/dev/null || true
    sleep 1.2
    fast_shot "clickgui_folders"
    # --- 2. a click turns ESP on and folds its settings out right under the row
    xdotool mousemove --sync $col_visuals $row3 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 1.8
    fast_shot "clickgui_popup"
    esc
    # --- 3. the same in another column: AutoArmor in «Игрок» opens under its own row
    open_clickgui
    xdotool mousemove --sync $col_player $row1 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 1.8
    fast_shot "clickgui_popup_right"
    esc
    # --- 4. module menu (right button) on the ESP row
    open_clickgui
    xdotool mousemove --sync $col_visuals $row3 2>/dev/null || true
    sleep 0.4
    xdotool click 3 2>/dev/null || true
    sleep 1.6
    fast_shot "clickgui_module_menu"
    esc
    # --- 5. column menu (right button) on the «Визуал» title bar: brings back hidden Trails/Halo
    open_clickgui
    xdotool mousemove --sync $col_visuals 52 2>/dev/null || true
    sleep 0.4
    xdotool click 3 2>/dev/null || true
    sleep 1.6
    fast_shot "clickgui_folder_menu"
    esc
    # --- 6. search: every column filters at once, the search panel lists the matches
    open_clickgui
    xdotool mousemove --sync 96 85 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 0.5
    xdotool type --delay 200 "es" 2>/dev/null || true
    sleep 0.3
    xdotool type --delay 200 "p" 2>/dev/null || true
    sleep 1.4
    fast_shot "clickgui_search"
    esc
    # --- 7. the settings pages: the gear in the Client title bar opens the modal on Interface;
    # the pill rail sits at X11 y=161: Интерфейс 381, Темы 474, Атмосфера мира 586, Конфиги 709,
    # Аккаунты 809, Клавиши 910.
    open_clickgui
    xdotool mousemove --sync 1248 46 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_page_interface"
    xdotool mousemove --sync 474 161 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_page_themes"
    xdotool mousemove --sync 586 161 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_page_ambience"
    xdotool mousemove --sync 709 161 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_page_configs"
    xdotool mousemove --sync 809 161 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.2
    fast_shot "clickgui_page_accounts"
    xdotool mousemove --sync 910 161 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_page_keys"
    esc
    # --- 8. bind modal: right-click the Chams row, the first menu item starts a bind capture
    open_clickgui
    xdotool mousemove --sync $col_visuals $row4 2>/dev/null || true
    sleep 0.4
    xdotool click 3 2>/dev/null || true
    sleep 1.2
    xdotool mousemove --sync $((col_visuals + 70)) $((row4 + 26)) 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 1.6
    fast_shot "clickgui_bind_modal"
    esc
    esc
    ls -l "$CAP"/clickgui_*.png 2>&1 || true
    exit 0
fi

if [ "${AQUA_ONLY_ATMO:-}" = "1" ]; then
    echo "=== Running atmosphere showcase: weather by time, snow edges, rain puddles, Ambience page ==="
    focus_window
    # Backdrop for the GUI frames: warm morning sky through the ambience
    # override file (server time commands are overridden by the client),
    # HUD hidden so the module list / island / hotbar stay out of the shots.
    printf '%s\n' "t1200|wclear" > "$RUN/config/zombie/ambience_shot.txt"
    sleep 3.0
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.6
    # --- ClickGui animation frames (stitched into a video locally):
    # open (panel settle + rows rise) -> tab switch (accent bar springs) ->
    # row expand -> live search -> close.
    # Logical 1024x576, X11 = logical * 1.25. Panel 820x470 at logical (102,53):
    # index strip center y=146 (X11), Visuals tab x=405, Ambience tab x=630, search capsule (890,96).
    # Master-detail body: module list rows at x=250 (X11), second row y=279; settings pane right.
    xdotool key --clearmodifiers Shift_R 2>/dev/null || true
    for i in 01 02 03 04 05 06 07 08 09 10; do sleep 0.12; fast_shot "vid_open_$i"; done
    sleep 1.6
    fast_shot "gui_combat"
    xdotool mousemove --sync 405 146 2>/dev/null || true
    sleep 0.3
    xdotool click 1 2>/dev/null || true
    for i in 01 02 03 04 05 06 07 08 09 10; do sleep 0.12; fast_shot "vid_tab_$i"; done
    sleep 1.6
    xdotool mousemove --sync 250 279 2>/dev/null || true
    xdotool click 1 2>/dev/null || true
    sleep 1.2
    fast_shot "gui_visuals"
    xdotool mousemove --sync 890 95 2>/dev/null || true
    xdotool click 1 2>/dev/null || true
    sleep 0.3
    xdotool type --delay 180 "vis" 2>/dev/null || true
    for i in 01 02 03 04 05 06 07 08; do sleep 0.14; fast_shot "vid_search_$i"; done
    sleep 1.4
    fast_shot "gui_search"
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 0.5
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 0.5
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    for i in 01 02 03 04 05 06 07 08; do sleep 0.12; fast_shot "vid_close_$i"; done
    sleep 0.8
    fast_shot "gui_closed_again"
    xdotool mousemove --sync 640 360 2>/dev/null || true
    # Stills: reopen, Visuals page with the second module selected, then the Ambience page.
    xdotool key --clearmodifiers Shift_R 2>/dev/null || true
    sleep 1.8
    xdotool mousemove --sync 405 146 2>/dev/null || true
    sleep 0.3
    xdotool click 1 2>/dev/null || true
    sleep 0.5
    xdotool mousemove --sync 250 279 2>/dev/null || true
    xdotool click 1 2>/dev/null || true
    sleep 1.6
    fast_shot "clickgui_modules"
    xdotool mousemove --sync 630 146 2>/dev/null || true
    sleep 0.3
    xdotool click 1 2>/dev/null || true
    sleep 1.6
    fast_shot "atmo_clickgui_page"
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 1.5
    printf '%s
' "t6000|wclear|boss" > "$RUN/config/zombie/ambience_shot.txt"
    sleep 7.0
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.5
    fast_shot "atmo_hud"
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.6
    for _ in 1 2 3 4; do
        xdotool mousemove_relative -- 0 -36 2>/dev/null || true
        sleep 0.25
    done
    sleep 1.0
    atmo_shot() {
        printf '%s\n' "$1" > "$RUN/config/zombie/ambience_shot.txt"
        sleep 8.0
        fast_shot "$2"
    }
    atmo_shot "t300|wclear|cam"   "atmo_real_dawn"
    atmo_shot "t6000|wclear|cam"          "atmo_real_noon"
    atmo_shot "t11700|wclear|cam" "atmo_real_sunset"
    atmo_shot "t18000|wclear|cam"  "atmo_real_night"
    atmo_shot "t10500|wthunder|cam" "atmo_fog_storm"
    atmo_shot "t6000|wclear|sky1|yaw180|pit-16|cam"  "atmo_sky_clear"
    atmo_shot "t600|wclear|sky2|yaw283|pit-3|cam"    "atmo_sky_morning"
    atmo_shot "t1100|wclear|sky3|yaw283|pit-3|cam"   "atmo_sky_frost"
    atmo_shot "t2200|wclear|sky4|yaw285|pit-8|cam"   "atmo_sky_golden"
    atmo_shot "t11900|wclear|sky5|yaw78|pit-2|cam"   "atmo_sky_sunset"
    atmo_shot "t12150|wclear|sky6|yaw78|pit-2|cam"   "atmo_sky_redsunset"
    atmo_shot "t11650|wclear|sky7|yaw78|pit-2|cam"   "atmo_sky_warmsunset"
    atmo_shot "t11200|wclear|sky8|yaw78|pit-5|cam"   "atmo_sky_summereve"
    atmo_shot "t18000|wclear|sky9|yaw180|pit-58|cam" "atmo_sky_night"
    for _ in 1 2 3 4 5 6; do
        xdotool mousemove_relative -- 0 36 2>/dev/null || true
        sleep 0.25
    done
    sleep 1.0
    atmo_shot "t6000|wclear|cam"  "atmo_snow_edges"
    atmo_shot "t9000|wrain|cam"     "atmo_rain_puddles"
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    ls -l "$CAP"/atmo_*.png 2>&1 || true
    exit 0
fi

if [ "${AQUA_ONLY_FOGSTYLES:-}" = "1" ]; then
    echo "=== Fog styles showcase: all 9 volumetric styles in noon light (|fogN token) ==="
    focus_window
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.6
    for _ in 1 2; do
        xdotool mousemove_relative -- 0 30 2>/dev/null || true
        sleep 0.25
    done
    sleep 1.0
    fog_shot() {
        printf 't6000|wclear|cam|%s\n' "$1" > "$RUN/config/zombie/ambience_shot.txt"
        sleep 7.0
        fast_shot "$2"
    }
    fog_shot "fog0" "fogstyle_morning_mist"
    fog_shot "fog1" "fogstyle_dense_valley"
    fog_shot "fog2" "fogstyle_atmospheric"
    fog_shot "fog3" "fogstyle_storm_bank"
    fog_shot "fog4" "fogstyle_autumn_haze"
    fog_shot "fog5" "fogstyle_swamp"
    fog_shot "fog6" "fogstyle_silent_hill"
    fog_shot "fog7" "fogstyle_golden_hour"
    fog_shot "fog8" "fogstyle_night_shroud"
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    ls -l "$CAP"/fogstyle_*.png 2>&1 || true
    exit 0
fi

if [ "${AQUA_ONLY_SKIES:-}" = "1" ]; then
    echo "=== Running fresh showcase for realistic skies by time/weather, TargetHUD hp, Swing/Hand & AltManager ==="
    focus_window
    run_slash_cmd() {
        # Press '/' directly so Minecraft opens command input with slash pre-filled even under llvmpipe
        xdotool key --clearmodifiers slash 2>/dev/null || true
        sleep 0.9
        xdotool type --delay 30 "$1" 2>/dev/null || true
        sleep 0.35
        xdotool key --clearmodifiers Return 2>/dev/null || true
        sleep 1.0
    }
    run_slash_cmd "time set day"
    run_slash_cmd "item replace entity @s weapon.mainhand with diamond_sword"
    run_slash_cmd "item replace entity @s weapon.offhand with shield"
    sleep 1.6
    # 1) CustomHand idle Sword 1.8 pose + compact Shield
    fast_shot "fresh_hand_custom"
    # 2) SwingAnimation mid-swing capture (slowed to 0.35x)
    xdotool click 1 2>/dev/null || true
    sleep 0.32
    fast_shot "fresh_swing_self"
    sleep 1.0
    # 3) Chat HUD editor preview: TargetHUD Ring with lowercase 'hp' suffix + standalone inline Lyrics
    xdotool key --clearmodifiers t 2>/dev/null || true
    sleep 3.5
    fast_shot "fresh_hud_ring_hp"
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 1.0
    # 4) ClickGui -> Ambience (11-slot dock, slot 5 = x=649, y=596) + Accounts (slot 9 = x=819, y=596)
    xdotool key --clearmodifiers Shift_R 2>/dev/null || true
    sleep 3.5
    xdotool mousemove --sync 180 245 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.2
    fast_shot "fresh_clickgui_skies"
    xdotool mousemove --sync 819 596 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.2
    fast_shot "fresh_clickgui_accounts"
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 1.0
    # 5) Pure cinematic sky frames (F1 hidden, tilted up to show full sky dome + horizon)
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.6
    for _ in 1 2 3 4; do
        xdotool mousemove_relative -- 0 -36 2>/dev/null || true
        sleep 0.25
    done
    sleep 1.0
    capture_sky() {
        local shot_token="$1"
        local slug="$2"
        printf '%s|cam\n' "$shot_token" > "$RUN/config/zombie/ambience_shot.txt"
        # Wait long enough for mood interpolation to settle + shaders to render a crisp frame
        sleep 7.5
        fast_shot "sky_${slug}"
    }
    capture_sky "t6000|wclear"  "real_noon"
    capture_sky "t300|wclear"   "real_dawn"
    capture_sky "t11700|wclear" "real_sunset"
    capture_sky "t18000|wclear" "real_night"
    capture_sky "t9000|wrain"   "real_rain"
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    ls -l "$CAP"/fresh_*.png "$CAP"/sky_*.png 2>&1 || true
    exit 0
fi

if [ "${AQUA_ONLY_NEW:-}" = "1" ]; then
    echo "=== Running showcase for SwingAnimation, CustomHand, Lyrics, TargetHUD Ring, Seasons & F5 exclusion ==="
    focus_window
    run_cmd() {
        xdotool key --clearmodifiers t 2>/dev/null || true
        sleep 0.5
        xdotool type --delay 25 "$1" 2>/dev/null || true
        sleep 0.3
        xdotool key --clearmodifiers Return 2>/dev/null || true
        sleep 0.8
    }
    run_cmd "/time set day"
    run_cmd "/item replace entity @s weapon.mainhand with diamond_sword"
    run_cmd "/item replace entity @s weapon.offhand with shield"
    sleep 1.4
    # 1) CustomHand idle Sword 1.8 pose + compact Shield
    fast_shot "new_hand_custom"
    # 2) SwingAnimation mid-swing capture (slowed to 0.35x so llvmpipe snaps right mid-slash!)
    xdotool click 1 2>/dev/null || true
    sleep 0.28
    fast_shot "new_swing_self"
    sleep 1.0
    # 3) Open chat -> HUD Editor previews: TargetHUD Кольцо HP (zero gap) + standalone inline Lyrics + Media without duplicate text
    xdotool key --clearmodifiers t 2>/dev/null || true
    sleep 3.5
    fast_shot "new_hud_lyrics_ring"
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 1.0
    # 4) Open ClickGUI -> Визуал tab (shows SwingAnimation & CustomHand) + Атмосфера tab (shows Сезоны)
    xdotool key --clearmodifiers Shift_R 2>/dev/null || true
    sleep 3.5
    xdotool mousemove --sync 505 596 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "new_clickgui_visuals"
    xdotool mousemove --sync 672 596 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "new_clickgui_seasons"
    xdotool key --clearmodifiers Escape 2>/dev/null || true
    sleep 1.0
    # 5) F5 third-person back at dawn (verify ZERO frost/icicles on player)
    printf 't300|wclear|cam\n' > "$RUN/config/zombie/ambience_shot.txt"
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.4
    xdotool key --clearmodifiers F5 2>/dev/null || true
    sleep 0.8
    for _ in 1 2 3; do
        xdotool mousemove_relative -- 0 32 2>/dev/null || true
        sleep 0.2
    done
    sleep 3.5
    fast_shot "new_f5_dawn_player"
    # 6) F5 third-person back on Blood flowers meadow (verify ZERO red carpet on player)
    printf 't1200|wclear|cam|blood\n' > "$RUN/config/zombie/ambience_shot.txt"
    xdotool keydown w 2>/dev/null || true
    sleep 3.0
    xdotool keyup w 2>/dev/null || true
    sleep 2.0
    fast_shot "new_f5_blood_player"
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    ls -l "$CAP"/new_*.png 2>&1 || true
    exit 0
fi

if [ "${AQUA_AMBIENCE_SHOWCASE:-}" = "1" ]; then
    echo "=== Running Ambience weather showcase ==="
    focus_window
    # Hide vanilla hand, crosshair and hotbar (F1) for pure cinematic frames
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.6
    # Flat wide-open world: tilt gently up so full sky dome + clean horizon are unobstructed
    for _ in 1 2 3; do
        xdotool mousemove_relative -- 0 -38 2>/dev/null || true
        sleep 0.25
    done
    sleep 1.2
    capture_ambience() {
        local shot_token="$1"
        local file_slug="$2"
        printf '%s|cam\n' "$shot_token" > "$RUN/config/zombie/ambience_shot.txt"
        # Wait 9s on dense storm weather so the particle pool fills cleanly; 7s otherwise
        if [ "$file_slug" = "real_storm" ]; then
            sleep 9.0
        else
            sleep 7.0
        fi
        fast_shot "ambience_${file_slug}"
    }
    # Fast shortcut when only iterating on the realistic cloud deck
    if [ "${AQUA_ONLY_BH:-}" = "1" ]; then
        capture_ambience "t6000|wclear" "real_noon"
        rm -f "$RUN/config/zombie/ambience_shot.txt"
        ls -l "$CAP"/ambience_real_noon*.png 2>&1 || true
        exit 0
    fi
    # Fast showcase for Blood Flowers (Lycoris radiata) season: wide meadow + walking crimson wake + close-up
    if [ "${AQUA_ONLY_BLOOD:-}" = "1" ]; then
        printf 't1200|wclear|cam|blood\n' > "$RUN/config/zombie/ambience_shot.txt"
        # Level camera slightly down so meadow fills lower 70% of frame
        for _ in 1 2 3 4 5; do
            xdotool mousemove_relative -- 0 36 2>/dev/null || true
            sleep 0.2
        done
        sleep 4.5
        fast_shot "ambience_blood_meadow"
        # Third-person back + walk forward to carve a swaying crimson river behind our boots
        xdotool key --clearmodifiers F5 2>/dev/null || true
        sleep 0.8
        for _ in 1 2; do
            xdotool mousemove_relative -- 0 38 2>/dev/null || true
            sleep 0.2
        done
        xdotool keydown w 2>/dev/null || true
        sleep 5.2
        xdotool keyup w 2>/dev/null || true
        sleep 0.6
        fast_shot "ambience_blood_wake"
        # Turn around in first-person looking low down into the fresh crimson blooms right behind us
        xdotool key --clearmodifiers F5 2>/dev/null || true
        sleep 0.35
        xdotool key --clearmodifiers F5 2>/dev/null || true
        sleep 0.35
        for _ in 1 2 3 4 5 6; do
            xdotool mousemove_relative -- 155 0 2>/dev/null || true
            sleep 0.14
        done
        for _ in 1 2; do
            xdotool mousemove_relative -- 0 26 2>/dev/null || true
            sleep 0.15
        done
        sleep 1.4
        fast_shot "ambience_blood_closeup"
        # Quick dawn horizon shot + rainy mist close-up + night short-trail fireflies
        printf 't300|wclear|cam\n' > "$RUN/config/zombie/ambience_shot.txt"
        for _ in 1 2; do
            xdotool mousemove_relative -- 0 -18 2>/dev/null || true
            sleep 0.15
        done
        sleep 3.0
        fast_shot "ambience_dawn_horizon"
        printf 't9000|wrain|cam\n' > "$RUN/config/zombie/ambience_shot.txt"
        for _ in 1 2; do
            xdotool mousemove_relative -- 0 -12 2>/dev/null || true
            sleep 0.15
        done
        sleep 3.2
        fast_shot "ambience_rain_mist"
        printf 't18000|wclear|ff\n' > "$RUN/config/zombie/ambience_shot.txt"
        sleep 3.2
        fast_shot "ambience_fireflies"
        rm -f "$RUN/config/zombie/ambience_shot.txt"
        ls -l "$CAP"/ambience_blood*.png "$CAP"/ambience_dawn_horizon.png "$CAP"/ambience_rain_mist.png "$CAP"/ambience_fireflies.png 2>&1 || true
        exit 0
    fi
    # R28: one realistic sky only -- the showcase walks the clock and weather instead of presets
    capture_ambience "t6000|wclear"   "real_noon"
    capture_ambience "t300|wclear"    "real_dawn"
    capture_ambience "t11700|wclear"  "real_sunset"
    capture_ambience "t18000|wclear"  "real_night"
    capture_ambience "t9000|wrain"    "real_rain"
    capture_ambience "t10500|wthunder" "real_storm"
    capture_ambience "t6000|wclear|fog6" "real_silent_hill"
    capture_ambience "t18000|wclear|ff"  "real_night_ff"

    # New sky dome mode showcase: fixed palettes with the sun/moon side in frame
    capture_ambience "t6000|wclear|sky1|yaw180|pit-16"  "sky_clear"
    capture_ambience "t600|wclear|sky2|yaw283|pit-3"    "sky_morning"
    capture_ambience "t1100|wclear|sky3|yaw283|pit-3"   "sky_frost"
    capture_ambience "t2200|wclear|sky4|yaw285|pit-8"   "sky_golden"
    capture_ambience "t11900|wclear|sky5|yaw78|pit-2"   "sky_sunset"
    capture_ambience "t12150|wclear|sky6|yaw78|pit-2"   "sky_redsunset"
    capture_ambience "t11650|wclear|sky7|yaw78|pit-2"   "sky_warmsunset"
    capture_ambience "t11200|wclear|sky8|yaw78|pit-5"   "sky_summereve"
    capture_ambience "t18000|wclear|sky9|yaw180|pit-58" "sky_night"

    # Firefly showcase (night sky + glowing thick fireflies with tapering 3D trails)
    printf 't18000|wclear|cam|ff\n' > "$RUN/config/zombie/ambience_shot.txt"
    sleep 2.0
    fast_shot "ambience_fireflies"
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    # Third-person back (single F5 press) + walk forward at dusk so the wet wake trails behind us!
    printf 't11700|wclear|cam\n' > "$RUN/config/zombie/ambience_shot.txt"
    xdotool key --clearmodifiers F5 2>/dev/null || true
    sleep 0.9
    for _ in 1 2 3; do
        xdotool mousemove_relative -- 0 58 2>/dev/null || true
        sleep 0.22
    done
    xdotool keydown w 2>/dev/null || true
    sleep 6.0
    xdotool keyup w 2>/dev/null || true
    sleep 1.4
    fast_shot "ambience_dusk_walk"
    # Return cleanly to first-person before opening ClickGUI
    xdotool key --clearmodifiers F5 2>/dev/null || true
    sleep 0.4
    xdotool key --clearmodifiers F5 2>/dev/null || true
    sleep 0.4
    rm -f "$RUN/config/zombie/ambience_shot.txt"
    # Open ClickGUI -> Ambience dock tab (672, 596) -> Общие + Небо + Цветокор
    xdotool key --clearmodifiers F1 2>/dev/null || true
    sleep 0.6
    xdotool key --clearmodifiers Shift_R 2>/dev/null || true
    sleep 4.0
    xdotool mousemove --sync 672 596 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.4
    fast_shot "clickgui_ambience_tab"
    # Row 1 (Небо): panel top 148 + inset 18 + header 33 + gap 8 + pad 8 + row0 28 + divider 5 = 248..276
    xdotool mousemove --sync 360 262 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_ambience_sky"
    # Grading row (moved up 2 rows after stars/fog removal): ~414..442
    xdotool mousemove --sync 360 428 2>/dev/null || true
    sleep 0.4
    xdotool click 1 2>/dev/null || true
    sleep 2.0
    fast_shot "clickgui_ambience_grading"
    ls -l "$CAP"/ambience_*.png "$CAP"/clickgui_*.png 2>&1 || true
    exit 0
fi

if [ -n "${AQUA_MODULES_JSON:-}" ]; then
    focus_window
    # Switch straight to third-person back (F5) and tilt camera down so ground FX are clearly framed
    xdotool keydown F5 2>/dev/null || true
    sleep 0.35
    xdotool keyup F5 2>/dev/null || true
    sleep 1.4
    xdotool mousemove_relative -- 0 115 2>/dev/null || true
    sleep 0.6
    # Back up over the open spawn clearing while holding Space long enough for 4fps ticks to register a jump
    xdotool keydown s 2>/dev/null || true
    sleep 0.9
    xdotool keydown space 2>/dev/null || true
    sleep 0.6
    xdotool keyup space 2>/dev/null || true
    sleep 0.9
    xdotool keyup s 2>/dev/null || true
    sleep 0.5
    fast_shot hud_f5_jump
    # Turn sideways and jump again to carve a curved Trail + a second JumpCircle
    xdotool mousemove_relative -- 145 20 2>/dev/null || true
    sleep 0.5
    xdotool keydown s 2>/dev/null || true
    sleep 0.8
    xdotool keydown space 2>/dev/null || true
    sleep 0.6
    xdotool keyup space 2>/dev/null || true
    sleep 0.7
    xdotool keyup s 2>/dev/null || true
    sleep 0.4
    fast_shot hud_f5_trail
    # Step back slightly without moving yaw for a clean third-person shot of Self + FakePlayer tags
    xdotool mousemove_relative -- -30 -55 2>/dev/null || true
    sleep 1.2
    fast_shot hud_f5_back
    # Third-person front (F5 again) tests nearer-tag occlusion over FakePlayer
    xdotool keydown F5 2>/dev/null || true
    sleep 0.35
    xdotool keyup F5 2>/dev/null || true
    sleep 1.6
    xdotool mousemove_relative -- 0 -45 2>/dev/null || true
    sleep 0.8
    fast_shot hud_f5_front
    # Return to first person
    xdotool keydown F5 2>/dev/null || true
    sleep 0.35
    xdotool keyup F5 2>/dev/null || true
    sleep 1.2
fi

focus_window
xdotool key --clearmodifiers t 2>/dev/null || true
sleep 4
shot hud_editor

# Capture the anchored compact HUD settings popover on left-edge, top-center, right-edge, and empty space
right_click_shot() {
    local rx="$1" ry="$2" name="$3"
    focus_window
    xdotool mousemove --sync "$rx" "$ry" 2>/dev/null || true
    sleep 0.5
    xdotool click 3 2>/dev/null || true
    sleep 2.2
    fast_shot "$name"
}
# Island (top center) -> popover appears neatly below it
right_click_shot 640 18 hud_panel_island
# Inventory (bottom left) -> popover appears neatly to its right, above the chat input
right_click_shot 120 490 hud_panel_inventory
# Scoreboard (right edge) -> popover flips neatly to its left, staying inside the screen
right_click_shot 1180 390 hud_panel_right
# Right-click empty area -> first click closes current popover, second click opens HUD-wide popover near cursor
xdotool mousemove --sync 640 320 2>/dev/null || true
sleep 0.4
xdotool click 3 2>/dev/null || true
sleep 0.8
xdotool click 3 2>/dev/null || true
sleep 2.2
fast_shot hud_panel_general

# Pressing Escape closes the popover cleanly before leaving chat
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 1.0
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 2

# ClickGui columns (the live layout: six category columns, sheets under the rows). The block
# above ended in the pause menu; close it so the game window is the only layer open here.
focus_window
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 1.2
xdotool key --clearmodifiers Shift_R 2>/dev/null || true
sleep 5
fast_shot clickgui_main
# --- the settings modal with the page pill rail: the gear sits at the right of the Client title
# (logical 998,37 -> X11 1248,46); the pill rail is at X11 y=161: Интерфейс 381, Темы 474,
# Атмосфера мира 586, Конфиги 709, Аккаунты 809, Клавиши 910.
xdotool mousemove --sync 1248 46 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.0
fast_shot clickgui_page_interface
xdotool mousemove --sync 474 161 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.0
fast_shot clickgui_themes
xdotool mousemove --sync 586 161 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.0
fast_shot clickgui_page_ambience
xdotool mousemove --sync 709 161 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.0
fast_shot clickgui_page_configs
xdotool mousemove --sync 809 161 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.2
fast_shot clickgui_page_accounts
xdotool mousemove --sync 910 161 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.0
fast_shot clickgui_page_keys
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 1.0
# --- the columns themselves, then the first Visuals row (ESP) turned on with its sheet under it.
# Columns (X11): Search 13..178, Combat 191..395, Movement 409..613, Visuals 627..831,
# Player 845..1049, Client 1063..1267; rows start at X11 y=80 every 25 px.
xdotool mousemove --sync 729 105 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 2.0
fast_shot clickgui_folders
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 1.0
# --- the search column: the search field sits at X11 (95, 82)
xdotool mousemove --sync 95 82 2>/dev/null || true
sleep 0.4
xdotool click 1 2>/dev/null || true
sleep 0.5
xdotool type --delay 200 "es" 2>/dev/null || true
sleep 0.3
xdotool type --delay 200 "p" 2>/dev/null || true
sleep 1.4
fast_shot clickgui_search
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 2

focus_window
xdotool key --clearmodifiers Escape 2>/dev/null || true
sleep 4
echo "=== Window title in singleplayer ===" > "$CAP/window_titles.txt"
wmctrl -l >> "$CAP/window_titles.txt" 2>&1 || true
shot pause_menu_vanilla

ls -l "$CAP"/*.png 2>&1 || true
