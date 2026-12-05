package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;

/**
 * Vertex formats used by the Aquamarine GUI renderer.
 * All custom elements are plain float attributes bound at sequential locations.
 */
public final class VertexFormatsAq {
    /** 2 floats: screen-space position. */
    public static final VertexFormatElement POS2 = register(VertexFormatElement.Usage.POSITION, 2);
    /** 4 floats: local shape parameters (width, height, radius, stroke). */
    public static final VertexFormatElement SHAPE4 = register(VertexFormatElement.Usage.POSITION, 4);
    /** 4 floats: draw parameters (mode, glow, phase, intensity). */
    public static final VertexFormatElement PARAMS4 = register(VertexFormatElement.Usage.POSITION, 4);

    /**
     * Position(2f) + local uv(2f) + color(4 x u8) + shape(4f) + params(4f).
     * Used by the SDF pipeline. Attribute locations: 0..4.
     */
    public static final VertexFormat SDF = VertexFormat.builder()
        .add("Position", POS2)
        .add("Texture", VertexFormatElement.UV)
        .add("Color", VertexFormatElement.COLOR)
        .add("Shape", SHAPE4)
        .add("Params", PARAMS4)
        .build();

    /** Position(2f) + uv(2f) + color(4 x u8). Used by the text pipeline. */
    public static final VertexFormat TEXT = VertexFormat.builder()
        .add("Position", POS2)
        .add("Texture", VertexFormatElement.UV)
        .add("Color", VertexFormatElement.COLOR)
        .build();

    /** Single vec2, fullscreen quads. */
    public static final VertexFormat FULLSCREEN = VertexFormat.builder()
        .add("Position", POS2)
        .build();

    private VertexFormatsAq() {
    }

    private static VertexFormatElement register(VertexFormatElement.Usage usage, int count) {
        int id = 0;
        while (VertexFormatElement.byId(id) != null) {
            id++;
            if (id >= 32) {
                throw new IllegalStateException("Too many mods registered VertexFormatElements");
            }
        }
        return VertexFormatElement.register(id, 0, VertexFormatElement.Type.FLOAT, usage, count);
    }
}
