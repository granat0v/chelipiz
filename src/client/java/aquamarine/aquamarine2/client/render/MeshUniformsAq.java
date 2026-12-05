package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import net.minecraft.client.gl.DynamicUniformStorage;
import org.joml.Matrix4f;

import java.nio.ByteBuffer;

/**
 * Per-frame uniform blocks shared by all custom pipelines.
 * <p>
 * MeshData  : projection + modelview (GUI space)<br>
 * FrameData : screen size + time (drives neon waves)
 */
public final class MeshUniformsAq {
    public static final int MESH_SIZE = new Std140SizeCalculator()
        .putMat4f()
        .putMat4f()
        .get();

    public static final int FRAME_SIZE = new Std140SizeCalculator()
        .putVec2()
        .putFloat()
        .putFloat()
        .putVec4()
        .putFloat()
        .putFloat()
        .putFloat()
        .putFloat()
        .get();

    private static final MeshData MESH_DATA = new MeshData();
    private static final FrameData FRAME_DATA = new FrameData();

    private static final DynamicUniformStorage<MeshData> MESH_STORAGE =
        new DynamicUniformStorage<>("Aquamarine - Mesh UBO", MESH_SIZE, 16);
    private static final DynamicUniformStorage<FrameData> FRAME_STORAGE =
        new DynamicUniformStorage<>("Aquamarine - Frame UBO", FRAME_SIZE, 16);

    private MeshUniformsAq() {
    }

    public static void beginFrame() {
        MESH_STORAGE.clear();
        FRAME_STORAGE.clear();
    }

    public static GpuBufferSlice writeMesh(Matrix4f projection, Matrix4f modelView) {
        MESH_DATA.projection = projection;
        MESH_DATA.modelView = modelView;
        return MESH_STORAGE.write(MESH_DATA);
    }

    public static GpuBufferSlice writeFrame(float screenWidth, float screenHeight, float time,
                                            float scissorX, float scissorY, float scissorW, float scissorH,
                                            boolean scissorOn) {
        FRAME_DATA.screenX = screenWidth;
        FRAME_DATA.screenY = screenHeight;
        FRAME_DATA.time = time;
        FRAME_DATA.scissorX = scissorX;
        FRAME_DATA.scissorY = scissorY;
        FRAME_DATA.scissorW = scissorW;
        FRAME_DATA.scissorH = scissorH;
        FRAME_DATA.scissorOn = scissorOn ? 1f : 0f;
        return FRAME_STORAGE.write(FRAME_DATA);
    }

    private static final class MeshData implements DynamicUniformStorage.Uploadable {
        private Matrix4f projection;
        private Matrix4f modelView;

        @Override
        public void write(ByteBuffer buffer) {
            Std140Builder.intoBuffer(buffer)
                .putMat4f(projection)
                .putMat4f(modelView);
        }
    }

    private static final class FrameData implements DynamicUniformStorage.Uploadable {
        private float screenX;
        private float screenY;
        private float time;
        private float scissorX;
        private float scissorY;
        private float scissorW;
        private float scissorH;
        private float scissorOn;

        @Override
        public void write(ByteBuffer buffer) {
            Std140Builder.intoBuffer(buffer)
                .putVec2(screenX, screenY)
                .putFloat(time)
                .putFloat(0f)
                .putVec4(scissorX, scissorY, scissorW, scissorH)
                .putFloat(scissorOn)
                .putFloat(0f)
                .putFloat(0f)
                .putFloat(0f);
        }
    }
}
