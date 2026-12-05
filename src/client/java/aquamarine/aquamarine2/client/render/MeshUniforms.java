package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import net.minecraft.client.gl.DynamicUniformStorage;
import org.joml.Matrix4f;

import java.nio.ByteBuffer;

/**
 * The MeshData uniform block shared by all Aquamarine UI pipelines.
 */
public class MeshUniforms {
    public static final int SIZE = new Std140SizeCalculator()
        .putMat4f()
        .putMat4f()
        .putVec4()
        .get();

    private static final Data DATA = new Data();

    private static final DynamicUniformStorage<Data> STORAGE = new DynamicUniformStorage<>("Aquamarine - Mesh UBO", SIZE, 128);

    public static void flipFrame() {
        STORAGE.clear();
    }

    public static GpuBufferSlice write(Matrix4f proj, Matrix4f modelView, float time, float resWidth, float resHeight, float guiScale) {
        DATA.proj = proj;
        DATA.modelView = modelView;
        DATA.time = time;
        DATA.resWidth = resWidth;
        DATA.resHeight = resHeight;
        DATA.guiScale = guiScale;
        return STORAGE.write(DATA);
    }

    private static final class Data implements DynamicUniformStorage.Uploadable {
        private Matrix4f proj;
        private Matrix4f modelView;
        private float time;
        private float resWidth;
        private float resHeight;
        private float guiScale;

        @Override
        public void write(ByteBuffer buffer) {
            Std140Builder.intoBuffer(buffer)
                .putMat4f(proj)
                .putMat4f(modelView)
                .putVec4(time, resWidth, resHeight, guiScale);
        }

        @Override
        public boolean equals(Object o) {
            return false;
        }
    }

    private MeshUniforms() {}
}
