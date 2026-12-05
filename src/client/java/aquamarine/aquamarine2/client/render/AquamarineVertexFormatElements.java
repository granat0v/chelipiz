package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.vertex.VertexFormatElement;

/**
 * Registers the custom vertex elements used by the Aquamarine UI renderer.
 * Elements are registered once, at class load.
 */
public abstract class AquamarineVertexFormatElements {
    /** 2D position (float2) - screen pixels. */
    public static final VertexFormatElement POS2 = VertexFormatElement.register(
        nextFreeId(), 0, VertexFormatElement.Type.FLOAT, VertexFormatElement.Usage.POSITION, 2
    );

    /** Rounded-rect description (float4): center x, center y, half width, half height. */
    public static final VertexFormatElement RECT = VertexFormatElement.register(
        nextFreeId(), 1, VertexFormatElement.Type.FLOAT, VertexFormatElement.Usage.UV, 4
    );

    /** Shape parameters (float4): radius, mode, extra1, extra2. */
    public static final VertexFormatElement PARAMS = VertexFormatElement.register(
        nextFreeId(), 2, VertexFormatElement.Type.FLOAT, VertexFormatElement.Usage.UV, 4
    );

    private AquamarineVertexFormatElements() {}

    private static int nextFreeId() {
        int id = 0;
        while (VertexFormatElement.byId(id) != null) {
            id++;
            if (id >= 32) throw new RuntimeException("Too many vertex format elements registered");
        }
        return id;
    }
}
