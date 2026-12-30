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
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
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
 * Atomic, reliable save/load for {@link ReplayClip} recordings as GZIP-compressed {@code .zrep} files
 * inside {@code <gameDir>/replays/}, preserving full actor metadata and first-person {@link ReplayClip.HandState}.
 */
public final class ReplayStorage {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/replay");
    private static final int FORMAT_VERSION = 2;
    private static final String EXT = ".zrep";
    private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
            .withZone(ZoneId.systemDefault());

    public record SavedReplay(Path path, String fileName, long sizeBytes, long modifiedMs, float seconds, String world) {
        public String sizeLabel() {
            if (sizeBytes < 1024L) {
                return sizeBytes + " B";
            }
            if (sizeBytes < 1024L * 1024L) {
                return (sizeBytes / 1024L) + " KB";
            }
            return String.format(Locale.ROOT, "%.1f MB", sizeBytes / (1024.0 * 1024.0));
        }
    }

    private ReplayStorage() {
    }

    public static Path directory() {
        try {
            return FabricLoader.getInstance().getGameDir().toAbsolutePath().normalize().resolve("replays");
        } catch (Throwable t) {
            return Path.of("replays").toAbsolutePath().normalize();
        }
    }

    public static Path save(ReplayClip clip) throws IOException {
        if (clip == null || clip.size() == 0) {
            throw new IOException("The recording is empty, nothing to save");
        }
        Path dir = directory();
        Files.createDirectories(dir);
        String stamp = FILE_TIME.format(Instant.ofEpochMilli(clip.createdAtMs()));
        Path target = dir.resolve("replay-" + stamp + EXT);
        int suffix = 2;
        while (Files.exists(target) && suffix < 1000) {
            target = dir.resolve("replay-" + stamp + "-" + suffix++ + EXT);
        }
        Path temp = dir.resolve(target.getFileName().toString() + ".tmp");

        JsonObject root = new JsonObject();
        root.addProperty("version", FORMAT_VERSION);
        root.addProperty("ticksPerFrame", clip.ticksPerFrame());
        root.addProperty("createdAt", clip.createdAtMs());
        root.addProperty("world", clip.worldName());
        root.addProperty("seconds", round2(clip.seconds()));

        // Deduplicated actor metadata dictionary
        Map<Integer, ReplayClip.ActorMeta> metaMap = new HashMap<>();
        List<ReplayClip.Frame> framesCopy = new ArrayList<>(clip.frames());
        for (ReplayClip.Frame f : framesCopy) {
            if (f == null || f.actors() == null) {
                continue;
            }
            for (ReplayClip.Actor a : f.actors()) {
                if (a != null && a.meta() != null) {
                    metaMap.putIfAbsent(a.id(), a.meta());
                }
            }
        }
        JsonObject actorsMeta = new JsonObject();
        for (Map.Entry<Integer, ReplayClip.ActorMeta> e : metaMap.entrySet()) {
            ReplayClip.ActorMeta m = e.getValue();
            JsonObject mo = new JsonObject();
            mo.addProperty("t", m.typeId() == null ? "minecraft:player" : m.typeId());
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

        // Deduplicated item dictionary for compact HandState encoding
        List<String> itemDict = new ArrayList<>();
        Map<String, Integer> itemIdx = new HashMap<>();
        itemDict.add("");
        itemIdx.put("", 0);

        JsonArray framesArr = new JsonArray();
        for (ReplayClip.Frame f : framesCopy) {
            if (f == null) {
                continue;
            }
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

            ReplayClip.HandState h = f.hand() != null ? f.hand() : ReplayClip.HandState.EMPTY;
            int mi = intern(h.mainItem(), itemDict, itemIdx);
            int oi = intern(h.offItem(), itemDict, itemIdx);
            JsonArray ha = new JsonArray();
            ha.add(mi);
            ha.add(oi);
            ha.add(round3(h.swing()));
            ha.add(h.swingOff() ? 1 : 0);
            ha.add(h.using() ? 1 : 0);
            ha.add(h.useOff() ? 1 : 0);
            ha.add(round2(h.useTicks()));
            ha.add(h.hurt());
            ha.add(round3(h.totemProgress()));
            fo.add("h", ha);

            JsonArray acts = new JsonArray();
            if (f.actors() != null) {
                for (ReplayClip.Actor a : f.actors()) {
                    if (a == null) {
                        continue;
                    }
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
            }
            fo.add("a", acts);
            framesArr.add(fo);
        }

        JsonArray dictArr = new JsonArray();
        for (String s : itemDict) {
            dictArr.add(s);
        }
        root.add("items", dictArr);
        root.add("frames", framesArr);

        try {
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                    new GZIPOutputStream(Files.newOutputStream(temp)), StandardCharsets.UTF_8))) {
                writer.write(root.toString());
                writer.flush();
            }
            if (!Files.exists(temp) || Files.size(temp) < 20L) {
                throw new IOException("The recording file came out empty");
            }
            try {
                Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ex) {
            try {
                Files.deleteIfExists(temp);
            } catch (IOException ignored) {
            }
            LOG.error("Failed saving replay to {}", target, ex);
            throw ex;
        }
        LOG.info("Saved replay {} ({} bytes, {} frames, {} s)", target, Files.size(target),
                framesCopy.size(), round2(clip.seconds()));
        return target;
    }

    private static int intern(String item, List<String> dict, Map<String, Integer> map) {
        String key = item == null ? "" : item;
        Integer existing = map.get(key);
        if (existing != null) {
            return existing;
        }
        int id = dict.size();
        dict.add(key);
        map.put(key, id);
        return id;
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

        List<String> itemDict = new ArrayList<>();
        if (root.has("items") && root.get("items").isJsonArray()) {
            for (JsonElement ie : root.getAsJsonArray("items")) {
                itemDict.add(ie.getAsString());
            }
        }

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

                ReplayClip.HandState hand = ReplayClip.HandState.EMPTY;
                if (fo.has("h") && fo.get("h").isJsonArray()) {
                    JsonArray ha = fo.getAsJsonArray("h");
                    if (ha.size() >= 9) {
                        int mi = ha.get(0).getAsInt();
                        int oi = ha.get(1).getAsInt();
                        String mainId = (mi >= 0 && mi < itemDict.size()) ? itemDict.get(mi) : "";
                        String offId = (oi >= 0 && oi < itemDict.size()) ? itemDict.get(oi) : "";
                        hand = new ReplayClip.HandState(mainId, offId, ha.get(2).getAsFloat(),
                                ha.get(3).getAsInt() != 0, ha.get(4).getAsInt() != 0,
                                ha.get(5).getAsInt() != 0, ha.get(6).getAsFloat(),
                                ha.get(7).getAsInt(), ha.get(8).getAsFloat());
                    }
                }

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
                frames.add(new ReplayClip.Frame(tick, actors, cx, cy, cz, yaw, pitch, sx, sy, sz, hand));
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
