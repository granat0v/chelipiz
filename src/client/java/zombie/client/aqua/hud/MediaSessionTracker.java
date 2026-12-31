package zombie.client.aqua.hud;

import zombie.client.aqua.TopHud;
import zombie.client.aqua.render.ColorUtil;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Real OS Media Session bridge capturing live song/video Title, Artist, Playback state, Timeline,
 * and center-cropped 128x128 Cover Art / Video Thumbnail with interactive Play/Pause/Prev/Next controls.
 * - Windows 10/11: Persistent hidden WinRT GlobalSystemMediaTransportControlsSessionManager worker.
 * - Linux: MPRIS via playerctl.
 */
public final class MediaSessionTracker {
    public static final MediaSessionTracker INSTANCE = new MediaSessionTracker();

    public record MediaSnapshot(
            boolean active,
            boolean playing,
            String title,
            String artist,
            float positionSec,
            float durationSec,
            int dominantColor,
            GpuTextureView coverTextureView
    ) {
    }

    private volatile boolean running = false;
    private Process helperProcess;
    private Path workDir;
    private Path cmdFile;
    private Path coverPngFile;

    // Shared volatile state updated by daemon thread, uploaded to GPU on render thread
    private volatile boolean hasSession = false;
    private volatile boolean playing = false;
    private volatile String title = "";
    private volatile String artist = "";
    private volatile float reportedPosSec = 0.0f;
    private volatile float reportedDurSec = 0.0f;
    private volatile long lastReportMs = 0L;

    private volatile byte[] pendingCoverPng = null;
    private volatile int pendingCoverVer = 0;
    private int uploadedCoverVer = 0;
    private NativeImageBackedTexture coverTexture = null;
    private int dominantColor = 0xFF34D8C6;

    private MediaSessionTracker() {
    }

    public synchronized void start() {
        if (running) {
            return;
        }
        running = true;
        Thread worker = new Thread(this::runBridgeLoop, "Aquamarine-MediaBridge");
        worker.setDaemon(true);
        worker.start();

        Runtime.getRuntime().addShutdownHook(new Thread(this::stop, "Aquamarine-MediaBridge-Stop"));
    }

    public synchronized void stop() {
        running = false;
        if (helperProcess != null) {
            helperProcess.destroyForcibly();
            helperProcess = null;
        }
    }

    public void sendCommand(String action) {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (os.contains("win")) {
            if (cmdFile != null) {
                try {
                    Files.writeString(cmdFile, action, StandardCharsets.UTF_8,
                            StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                } catch (Exception ignored) {
                }
            }
        } else if (os.contains("linux")) {
            String pCmd = switch (action) {
                case "TOGGLE" -> "play-pause";
                case "NEXT" -> "next";
                case "PREV" -> "previous";
                default -> null;
            };
            if (pCmd != null) {
                Thread.ofVirtual().start(() -> {
                    try {
                        new ProcessBuilder("playerctl", pCmd).start().waitFor(2, TimeUnit.SECONDS);
                    } catch (Exception ignored) {
                    }
                });
            }
        }
    }

    /**
     * Called on Minecraft's client render thread to upload cover textures safely and compute smooth timeline position.
     */
    public MediaSnapshot pollRenderSnapshot() {
        int ver = pendingCoverVer;
        if (ver != uploadedCoverVer) {
            byte[] png = pendingCoverPng;
            uploadedCoverVer = ver;
            if (png != null && png.length > 0) {
                try (InputStream in = new ByteArrayInputStream(png)) {
                    NativeImage img = NativeImage.read(in);
                    dominantColor = extractVibrantAccent(img);
                    if (coverTexture != null) {
                        coverTexture.close();
                    }
                    coverTexture = new NativeImageBackedTexture(() -> "aquamarine_media_cover", img);
                } catch (Exception e) {
                    TopHud.LOGGER.debug("Cover decode skipped: {}", e.getMessage());
                }
            } else {
                if (coverTexture != null) {
                    coverTexture.close();
                    coverTexture = null;
                }
            }
        }

        if (!hasSession || title == null || title.isBlank()) {
            return new MediaSnapshot(false, false, "", "", 0f, 0f, dominantColor, null);
        }

        float pos = reportedPosSec;
        float dur = Math.max(0.0f, reportedDurSec);
        if (playing && lastReportMs > 0L) {
            float elapsed = Math.max(0.0f, (System.currentTimeMillis() - lastReportMs) / 1000.0f);
            pos += Math.min(elapsed, 3.0f);
            if (dur > 0.5f && pos > dur) {
                pos = dur;
            }
        }
        GpuTextureView view = coverTexture != null ? coverTexture.getGlTextureView() : null;
        return new MediaSnapshot(true, playing, title, artist == null ? "" : artist, pos, dur, dominantColor, view);
    }

    private void runBridgeLoop() {
        try {
            workDir = Files.createTempDirectory("aquamarine_media_");
            cmdFile = workDir.resolve("cmd.txt");
            coverPngFile = workDir.resolve("cover.png");
        } catch (Exception e) {
            return;
        }

        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (os.contains("win")) {
            runWindowsSmtcWorker();
        } else if (os.contains("linux")) {
            runLinuxMprisWorker();
        }
    }

    private void runWindowsSmtcWorker() {
        try {
            Path ps1 = workDir.resolve("smtc_bridge.ps1");
            Path tmpArt = workDir.resolve("cover_tmp.png");
            String script = buildWindowsSmtcPowerShellScript(
                    cmdFile.toAbsolutePath().toString().replace("'", "''"),
                    tmpArt.toAbsolutePath().toString().replace("'", "''"),
                    coverPngFile.toAbsolutePath().toString().replace("'", "''")
            );
            Files.writeString(ps1, script, StandardCharsets.UTF_8);

            while (running) {
                try {
                    ProcessBuilder pb = new ProcessBuilder(
                            "powershell.exe",
                            "-NoLogo",
                            "-NoProfile",
                            "-NonInteractive",
                            "-ExecutionPolicy", "Bypass",
                            "-WindowStyle", "Hidden",
                            "-File", ps1.toAbsolutePath().toString()
                    );
                    pb.redirectErrorStream(true);
                    helperProcess = pb.start();

                    int lastSeenArtVer = -1;
                    try (BufferedReader reader = new BufferedReader(
                            new InputStreamReader(helperProcess.getInputStream(), StandardCharsets.UTF_8))) {
                        String line;
                        while (running && (line = reader.readLine()) != null) {
                            line = line.trim();
                            if (!line.startsWith("{") || !line.endsWith("}")) {
                                continue;
                            }
                            try {
                                JsonObject obj = JsonParser.parseString(line).getAsJsonObject();
                                boolean active = obj.has("active") && obj.get("active").getAsBoolean();
                                if (!active) {
                                    hasSession = false;
                                    playing = false;
                                    continue;
                                }
                                String t = obj.has("title") ? obj.get("title").getAsString() : "";
                                String a = obj.has("artist") ? obj.get("artist").getAsString() : "";
                                boolean pl = obj.has("playing") && obj.get("playing").getAsBoolean();
                                float pos = obj.has("pos") ? obj.get("pos").getAsFloat() : 0f;
                                float dur = obj.has("dur") ? obj.get("dur").getAsFloat() : 0f;
                                int artVer = obj.has("art") ? obj.get("art").getAsInt() : 0;

                                title = t;
                                artist = a;
                                playing = pl;
                                reportedPosSec = Math.max(0f, pos);
                                reportedDurSec = Math.max(0f, dur);
                                lastReportMs = System.currentTimeMillis();
                                hasSession = !t.isBlank();

                                if (artVer != lastSeenArtVer) {
                                    lastSeenArtVer = artVer;
                                    if (artVer > 0 && Files.exists(coverPngFile)) {
                                        pendingCoverPng = Files.readAllBytes(coverPngFile);
                                    } else {
                                        pendingCoverPng = null;
                                    }
                                    pendingCoverVer++;
                                }
                            } catch (Exception ignored) {
                            }
                        }
                    }
                } catch (Exception ignored) {
                }
                if (running) {
                    Thread.sleep(2500L);
                }
            }
        } catch (InterruptedException ignored) {
        } catch (Exception e) {
            TopHud.LOGGER.debug("Windows SMTC helper unavailable: {}", e.getMessage());
        }
    }

    private void runLinuxMprisWorker() {
        String lastArtUrl = "";
        while (running) {
            try {
                Process p = new ProcessBuilder(
                        "playerctl", "metadata", "--format",
                        "{{status}}\t{{title}}\t{{artist}}\t{{position}}\t{{mpris:length}}\t{{mpris:artUrl}}"
                ).start();
                boolean finished = p.waitFor(1500, TimeUnit.MILLISECONDS);
                if (!finished) {
                    p.destroyForcibly();
                } else if (p.exitValue() == 0) {
                    String out = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
                    String[] parts = out.split("\t", -1);
                    if (parts.length >= 3 && !parts[1].isBlank()) {
                        playing = "Playing".equalsIgnoreCase(parts[0].trim());
                        title = parts[1].trim();
                        artist = parts[2].trim();
                        reportedPosSec = parts.length >= 4 ? parseMicros(parts[3]) : 0f;
                        reportedDurSec = parts.length >= 5 ? parseMicros(parts[4]) : 0f;
                        lastReportMs = System.currentTimeMillis();
                        hasSession = true;

                        String artUrl = parts.length >= 6 ? parts[5].trim() : "";
                        if (!artUrl.equals(lastArtUrl)) {
                            lastArtUrl = artUrl;
                            pendingCoverPng = fetchAndCropCoverToPng(artUrl);
                            pendingCoverVer++;
                        }
                    } else {
                        hasSession = false;
                    }
                } else {
                    hasSession = false;
                }
                Thread.sleep(900L);
            } catch (InterruptedException ie) {
                break;
            } catch (Exception e) {
                hasSession = false;
                try {
                    Thread.sleep(3500L);
                } catch (InterruptedException ie) {
                    break;
                }
            }
        }
    }

    private static float parseMicros(String s) {
        try {
            return Long.parseLong(s.trim()) / 1_000_000.0f;
        } catch (Exception e) {
            return 0.0f;
        }
    }

    private static byte[] fetchAndCropCoverToPng(String artUrl) {
        if (artUrl == null || artUrl.isBlank()) {
            return null;
        }
        try {
            BufferedImage src;
            if (artUrl.startsWith("file://")) {
                src = ImageIO.read(Path.of(URI.create(artUrl)).toFile());
            } else if (artUrl.startsWith("http://") || artUrl.startsWith("https://")) {
                src = ImageIO.read(URI.create(artUrl).toURL());
            } else {
                return null;
            }
            if (src == null) {
                return null;
            }
            int side = Math.min(src.getWidth(), src.getHeight());
            int sx = (src.getWidth() - side) / 2;
            int sy = (src.getHeight() - side) / 2;
            BufferedImage sub = src.getSubimage(sx, sy, side, side);
            BufferedImage scaled = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = scaled.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(sub, 0, 0, 128, 128, null);
            g.dispose();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(scaled, "PNG", baos);
            return baos.toByteArray();
        } catch (Exception e) {
            return null;
        }
    }

    private static int extractVibrantAccent(NativeImage img) {
        long rSum = 0, gSum = 0, bSum = 0, wSum = 0;
        int w = img.getWidth();
        int h = img.getHeight();
        for (int y = 4; y < h - 4; y += 4) {
            for (int x = 4; x < w - 4; x += 4) {
                int argb = img.getColorArgb(x, y);
                int r = ColorUtil.red(argb);
                int g = ColorUtil.green(argb);
                int b = ColorUtil.blue(argb);
                int max = Math.max(r, Math.max(g, b));
                int min = Math.min(r, Math.min(g, b));
                int sat = max - min;
                int weight = 1 + sat * 2;
                if (max > 28 && min < 235) {
                    rSum += (long) r * weight;
                    gSum += (long) g * weight;
                    bSum += (long) b * weight;
                    wSum += weight;
                }
            }
        }
        if (wSum <= 0) {
            return 0xFF34D8C6;
        }
        int r = (int) (rSum / wSum);
        int g = (int) (gSum / wSum);
        int b = (int) (bSum / wSum);
        float[] hsb = ColorUtil.argbToHsb(ColorUtil.rgb(r, g, b));
        return ColorUtil.hsbToArgb(hsb[0], Math.max(0.45f, Math.min(0.85f, hsb[1])), Math.max(0.75f, hsb[2]), 255);
    }

    private static String buildWindowsSmtcPowerShellScript(String cmdPath, String tmpArtPath, String finalArtPath) {
        return "[Console]::OutputEncoding = [System.Text.Encoding]::UTF8\n"
                + "$ErrorActionPreference = 'SilentlyContinue'\n"
                + "Add-Type -AssemblyName System.Runtime.WindowsRuntime\n"
                + "Add-Type -AssemblyName System.Drawing\n"
                + "$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {\n"
                + "    $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'\n"
                + "})[0]\n"
                + "Function Await($Op, $Type) {\n"
                + "    if ($null -eq $Op) { return $null }\n"
                + "    $t = $asTaskGeneric.MakeGenericMethod($Type).Invoke($null, @($Op))\n"
                + "    $t.Wait(1500) | Out-Null\n"
                + "    return $t.Result\n"
                + "}\n"
                + "[Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime] | Out-Null\n"
                + "[Windows.Storage.Streams.DataReader,Windows.Storage.Streams,ContentType=WindowsRuntime] | Out-Null\n"
                + "$mgr = Await ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])\n"
                + "$cmdFile = '" + cmdPath + "'\n"
                + "$tmpArt = '" + tmpArtPath + "'\n"
                + "$finArt = '" + finalArtPath + "'\n"
                + "$lastKey = ''\n"
                + "$artVer = 0\n"
                + "while ($true) {\n"
                + "    $sessions = $mgr.GetSessions()\n"
                + "    $cur = $null\n"
                + "    foreach ($s in $sessions) {\n"
                + "        if ($s.GetPlaybackInfo().PlaybackStatus.ToString() -eq 'Playing') { $cur = $s; break }\n"
                + "    }\n"
                + "    if ($null -eq $cur) { $cur = $mgr.GetCurrentSession() }\n"
                + "    if (Test-Path $cmdFile) {\n"
                + "        $act = (Get-Content -Raw $cmdFile).Trim()\n"
                + "        Remove-Item -Force $cmdFile\n"
                + "        if ($null -ne $cur) {\n"
                + "            if ($act -eq 'TOGGLE') { Await ($cur.TryTogglePlayPauseAsync()) ([bool]) | Out-Null }\n"
                + "            elseif ($act -eq 'NEXT') { Await ($cur.TrySkipNextAsync()) ([bool]) | Out-Null }\n"
                + "            elseif ($act -eq 'PREV') { Await ($cur.TrySkipPreviousAsync()) ([bool]) | Out-Null }\n"
                + "        }\n"
                + "    }\n"
                + "    if ($null -eq $cur) {\n"
                + "        [Console]::WriteLine('{\"active\":false}')\n"
                + "        Start-Sleep -Milliseconds 900\n"
                + "        continue\n"
                + "    }\n"
                + "    $props = Await ($cur.TryGetMediaPropertiesAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsMediaProperties])\n"
                + "    $pb = $cur.GetPlaybackInfo()\n"
                + "    $tl = $cur.GetTimelineProperties()\n"
                + "    $title = if ($props.Title) { $props.Title } else { '' }\n"
                + "    $artist = if ($props.Artist) { $props.Artist } else { '' }\n"
                + "    $key = \"$title|$artist\"\n"
                + "    if ($key -ne $lastKey -and $title.Length -gt 0) {\n"
                + "        $lastKey = $key\n"
                + "        $savedArt = $false\n"
                + "        if ($null -ne $props.Thumbnail) {\n"
                + "            $stm = Await ($props.Thumbnail.OpenReadAsync()) ([Windows.Storage.Streams.IRandomAccessStreamWithContentType])\n"
                + "            if ($null -ne $stm -and $stm.Size -gt 0 -and $stm.Size -lt 15000000) {\n"
                + "                $sz = [uint32]$stm.Size\n"
                + "                $dr = [Windows.Storage.Streams.DataReader]::new($stm.GetInputStreamAt(0))\n"
                + "                $ld = Await ($dr.LoadAsync($sz)) ([uint32])\n"
                + "                $buf = New-Object byte[] $ld\n"
                + "                $dr.ReadBytes($buf)\n"
                + "                $dr.Dispose()\n"
                + "                $ms = New-Object System.IO.MemoryStream(,$buf)\n"
                + "                $bmp = [System.Drawing.Bitmap]::new($ms)\n"
                + "                $side = [Math]::Min($bmp.Width, $bmp.Height)\n"
                + "                $sx = [int](($bmp.Width - $side) / 2)\n"
                + "                $sy = [int](($bmp.Height - $side) / 2)\n"
                + "                $dst = New-Object System.Drawing.Bitmap(128, 128)\n"
                + "                $g = [System.Drawing.Graphics]::FromImage($dst)\n"
                + "                $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic\n"
                + "                $srcRect = New-Object System.Drawing.Rectangle($sx, $sy, $side, $side)\n"
                + "                $dstRect = New-Object System.Drawing.Rectangle(0, 0, 128, 128)\n"
                + "                $g.DrawImage($bmp, $dstRect, $srcRect, [System.Drawing.GraphicsUnit]::Pixel)\n"
                + "                $g.Dispose(); $bmp.Dispose(); $ms.Dispose()\n"
                + "                $dst.Save($tmpArt, [System.Drawing.Imaging.ImageFormat]::Png)\n"
                + "                $dst.Dispose()\n"
                + "                Move-Item -Force $tmpArt $finArt\n"
                + "                $artVer++\n"
                + "                $savedArt = $true\n"
                + "            }\n"
                + "            if ($null -ne $stm) { $stm.Dispose() }\n"
                + "        }\n"
                + "        if (-not $savedArt) { $artVer = 0 }\n"
                + "    }\n"
                + "    $outObj = @{\n"
                + "        active = ($title.Length -gt 0)\n"
                + "        playing = ($pb.PlaybackStatus.ToString() -eq 'Playing')\n"
                + "        title = $title\n"
                + "        artist = $artist\n"
                + "        pos = [Math]::Round($tl.Position.TotalSeconds, 1)\n"
                + "        dur = [Math]::Round($tl.EndTime.TotalSeconds, 1)\n"
                + "        art = $artVer\n"
                + "    }\n"
                + "    [Console]::WriteLine(($outObj | ConvertTo-Json -Compress))\n"
                + "    Start-Sleep -Milliseconds 850\n"
                + "}\n";
    }
}
