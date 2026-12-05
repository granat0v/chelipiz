package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;

/**
 * Vertex formats used by the Aquamarine UI renderer.
 * Attribute order matters: it defines the location of each attribute in the shaders.
 */
public abstract class AquamarineVertexFormats {
    /** pos2 only - fullscreen quads (blur). */
    public static final VertexFormat POS2 = VertexFormat.builder()
        .add("Position", AquamarineVertexFormatElements.POS2)
        .build();

    /** pos2 + color. */
    public static final VertexFormat POS2_COLOR = VertexFormat.builder()
        .add("Position", AquamarineVertexFormatElements.POS2)
        .add("Color", VertexFormatElement.COLOR)
        .build();

    /** pos2 + uv + color - used for fonts, icons and textures. */
    public static final VertexFormat POS2_TEX_COLOR = VertexFormat.builder()
        .add("Position", AquamarineVertexFormatElements.POS2)
        .add("Texture", VertexFormatElement.UV)
        .add("Color", VertexFormatElement.COLOR)
        .build();

    /** pos2 + rect + params + color - signed distance field shapes. */
    public static final VertexFormat SDF = VertexFormat.builder()
        .add("Position", AquamarineVertexFormatElements.POS2)
        .add("Rect", AquamarineVertexFormatElements.RECT)
        .add("Params", AquamarineVertexFormatElements.PARAMS)
        .add("Color", VertexFormatElement.COLOR)
        .build();

    private AquamarineVertexFormats() {}
}
