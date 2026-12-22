package zombie.client.replay;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/**
 * Saves and loads {@link ReplayClip} recordings as compact GZIP-compressed {@code .zrep} files
 * inside {@code <gameDir>/replays/}. Replays up to 3 minutes compress to a few hundred kilobytes
 * and can be replayed anytime in first-person POV, orbit or free camera.
 */
public final class ReplayStorage {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/replay");
    private static final int FORMAT_VERSION = 1;
    private static final String EXT = ".zrep";
    private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
            .withZone(ZoneId.systemDefault());

    public record SavedReplay(Path path, String fileName, long sizeBytes, long modifiedMs, float seconds, String world) {
        public String sizeLabel() {
            if (sizeBytes < 1024L) {
                return sizeBytes + " Б";
            }
            if (sizeBytes < 1024L * 1024L) {
                return (sizeBytes / 1024L) + " КБ";
            }
            return String.format(Locale.ROOT, "%.1f МБ", sizeBytes / (1024.0 * 1024.0));
        }
    }

    private ReplayStorage() {
    }

    public static Path directory() {
        return FabricLoader.getInstance().getGameDir().resolve("replays");
    }

    public static Path save(ReplayClip clip) throws IOException {
        Path dir = directory();
        Files.createDirectories(dir);
        String stamp = FILE_TIME.format(Instant.ofEpochMilli(clip.createdAtMs()));
        Path target = dir.resolve("replay-" + stamp + EXT);
        int suffix = 2;
        while (Files.exists(target) && suffix < 100) {
            target = dir.resolve("replay-" + stamp + "-" + suffix++ + EXT);
        }

        JsonObject root = new JsonObject();
        root.addProperty("version", FORMAT_VERSION);
        root.addProperty("ticksPerFrame", clip.ticksPerFrame());
        root.addProperty("createdAt", clip.createdAtMs());
        root.addProperty("world", clip.worldName());
        root.addProperty("seconds", round2(clip.seconds()));

        // Store unique actor metadata once in a dictionary to keep 3-minute files tiny
        Map<Integer, ReplayClip.ActorMeta> metaMap = new HashMap<>();
        for (ReplayClip.Frame f : clip.frames()) {
            for (ReplayClip.Actor a : f.actors()) {
                if (a.meta() != null) {
                    metaMap.putIfAbsent(a.id(), a.meta());
                }
            }
        }
        JsonObject actorsMeta = new JsonObject();
        for (Map.Entry<Integer, ReplayClip.ActorMeta> e : metaMap.entrySet()) {
            ReplayClip.ActorMeta m = e.getValue();
            JsonObject mo = new JsonObject();
            mo.addProperty("t", m.typeId());
            if (m.name() != null && !m.name().isEmpty()) {
                mo.addProperty("n", m.name());
            }
            if (m.uuid() != null && !m.uuid().isEmpty()) {
                mo.addProperty("u", m.uuid());
            }
            if (m.gear() != null && m.gear().length > 0) {
                boolean any = false;
                JsonArray ga = new JsonArray();
                for (String g : m.gear()) {
                    String val = g == null ? "" : g;
                    if (!val.isEmpty()) {
                        any = true;
                    }
                    ga.add(val);
                }
                if (any) {
                    mo.add("g", ga);
                }
            }
            actorsMeta.add(String.valueOf(e.getKey()), mo);
        }
        root.add("actors", actorsMeta);

        JsonArray framesArr = new JsonArray();
        for (ReplayClip.Frame f : clip.frames()) {
            JsonObject fo = new JsonObject();
            fo.addProperty("tk", f.tick());
            JsonArray cam = new JsonArray();
            cam.add(round3(f.camX()));
            cam.add(round3(f.camY()));
            cam.add(round3(f.camZ()));
            cam.add(round2(f.yaw()));
            cam.add(round2(f.pitch()));
            cam.add(round3(f.selfX()));
            cam.add(round3(f.selfY()));
            cam.add(round3(f.selfZ()));
            fo.add("c", cam);

            JsonArray acts = new JsonArray();
            for (ReplayClip.Actor a : f.actors()) {
                JsonArray aa = new JsonArray();
                aa.add(a.id());
                aa.add(round3(a.x()));
                aa.add(round3(a.y()));
                aa.add(round3(a.z()));
                aa.add(a.self() ? 1 : 0);
                ReplayClip.Pose p = a.pose();
                if (p != null) {
                    aa.add(round2(p.bodyYaw()));
                    aa.add(round2(p.headYaw()));
                    aa.add(round2(p.pitch()));
                    aa.add(p.hurtTime());
                    aa.add(round3(p.swing()));
                    aa.add(round3(p.limb()));
                    aa.add(round3(p.limbAmp()));
                }
                acts.add(aa);
            }
            fo.add("a", acts);
            framesArr.add(fo);
        }
        root.add("frames", framesArr);

        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                new GZIPOutputStream(Files.newOutputStream(target)), StandardCharsets.UTF_8))) {
            writer.write(root.toString());
        }
        LOG.info("Saved replay {} ({} frames, {} s)", target.getFileName(), clip.size(), round2(clip.seconds()));
        return target;
    }

    public static ReplayClip load(Path path) throws IOException {
        JsonObject root;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new GZIPInputStream(Files.newInputStream(path)), StandardCharsets.UTF_8))) {
            root = JsonParser.parseReader(reader).getAsJsonObject();
        }
        int tpf = root.has("ticksPerFrame") ? Math.max(1, root.get("ticksPerFrame").getAsInt()) : 1;
        long createdAt = root.has("createdAt") ? root.get("createdAt").getAsLong() : Files.getLastModifiedTime(path).toMillis();
        String world = root.has("world") ? root.get("world").getAsString() : "";

        Map<Integer, ReplayClip.ActorMeta> metaMap = new HashMap<>();
        if (root.has("actors") && root.get("actors").isJsonObject()) {
            JsonObject am = root.getAsJsonObject("actors");
            for (Map.Entry<String, JsonElement> e : am.entrySet()) {
                try {
                    int id = Integer.parseInt(e.getKey());
                    JsonObject mo = e.getValue().getAsJsonObject();
                    String typeId = mo.has("t") ? mo.get("t").getAsString() : "minecraft:player";
                    String name = mo.has("n") ? mo.get("n").getAsString() : "";
                    String uuid = mo.has("u") ? mo.get("u").getAsString() : "";
                    String[] gear = new String[6];
                    if (mo.has("g") && mo.get("g").isJsonArray()) {
                        JsonArray ga = mo.getAsJsonArray("g");
                        for (int i = 0; i < Math.min(6, ga.size()); i++) {
                            gear[i] = ga.get(i).getAsString();
                        }
                    }
                    metaMap.put(id, new ReplayClip.ActorMeta(typeId, name, uuid, gear));
                } catch (RuntimeException ignored) {
                }
            }
        }

        List<ReplayClip.Frame> frames = new ArrayList<>();
        JsonArray fa = root.getAsJsonArray("frames");
        if (fa != null) {
            for (JsonElement fe : fa) {
                JsonObject fo = fe.getAsJsonObject();
                long tick = fo.has("tk") ? fo.get("tk").getAsLong() : frames.size();
                JsonArray cam = fo.getAsJsonArray("c");
                double cx = cam.get(0).getAsDouble();
                double cy = cam.get(1).getAsDouble();
                double cz = cam.get(2).getAsDouble();
                float yaw = cam.get(3).getAsFloat();
                float pitch = cam.get(4).getAsFloat();
                double sx = cam.get(5).getAsDouble();
                double sy = cam.get(6).getAsDouble();
                double sz = cam.get(7).getAsDouble();

                List<ReplayClip.Actor> actors = new ArrayList<>();
                JsonArray acts = fo.getAsJsonArray("a");
                if (acts != null) {
                    for (JsonElement ae : acts) {
                        JsonArray aa = ae.getAsJsonArray();
                        int id = aa.get(0).getAsInt();
                        double x = aa.get(1).getAsDouble();
                        double y = aa.get(2).getAsDouble();
                        double z = aa.get(3).getAsDouble();
                        boolean self = aa.get(4).getAsInt() != 0;
                        ReplayClip.Pose pose = null;
                        if (aa.size() >= 12) {
                            pose = new ReplayClip.Pose(
                                    aa.get(5).getAsFloat(),
                                    aa.get(6).getAsFloat(),
                                    aa.get(7).getAsFloat(),
                                    aa.get(8).getAsInt(),
                                    aa.get(9).getAsFloat(),
                                    aa.get(10).getAsFloat(),
                                    aa.get(11).getAsFloat());
                        }
                        actors.add(new ReplayClip.Actor(id, null, x, y, z, self, pose, metaMap.get(id)));
                    }
                }
                frames.add(new ReplayClip.Frame(tick, actors, cx, cy, cz, yaw, pitch, sx, sy, sz));
            }
        }
        return new ReplayClip(frames, tpf, world, createdAt);
    }

    public static List<SavedReplay> list() {
        Path dir = directory();
        if (!Files.isDirectory(dir)) {
            return List.of();
        }
        List<SavedReplay> out = new ArrayList<>();
        try (Stream<Path> s = Files.list(dir)) {
            for (Path p : s.toList()) {
                if (!Files.isRegularFile(p)) {
                    continue;
                }
                String name = p.getFileName().toString();
                if (!name.toLowerCase(Locale.ROOT).endsWith(EXT)) {
                    continue;
                }
                try {
                    long size = Files.size(p);
                    long mod = Files.getLastModifiedTime(p).toMillis();
                    float secs = 0f;
                    String world = "";
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                            new GZIPInputStream(Files.newInputStream(p)), StandardCharsets.UTF_8))) {
                        JsonObject o = JsonParser.parseReader(reader).getAsJsonObject();
                        if (o.has("seconds")) {
                            secs = o.get("seconds").getAsFloat();
                        }
                        if (o.has("world")) {
                            world = o.get("world").getAsString();
                        }
                    } catch (Throwable ignored) {
                    }
                    out.add(new SavedReplay(p, name, size, mod, secs, world));
                } catch (IOException ignored) {
                }
            }
        } catch (IOException ignored) {
            return List.of();
        }
        out.sort(Comparator.comparingLong(SavedReplay::modifiedMs).reversed());
        return out;
    }

    public static void openFolder() {
        try {
            Path dir = directory();
            Files.createDirectories(dir);
            Util.getOperatingSystem().open(dir);
        } catch (Exception e) {
            LOG.warn("Could not open replay folder", e);
        }
    }

    private static double round3(double v) {
        return Math.round(v * 1000.0) / 1000.0;
    }

    private static double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
