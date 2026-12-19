package aquamarine.aquamarine2.client.render.world;

import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import org.lwjgl.system.MemoryUtil;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Heights of the topmost rain-blocking block of every column around the player (the client's
 * {@code MOTION_BLOCKING} heightmap) plus what that block is, uploaded as an RG32F texture for the wet pass.
 *
 * <p>The window follows the player in steps of 8 blocks; when it moves the overlapping part is kept and only the
 * new strips are read. A few rows are re-read every tick to pick up placed and broken blocks and freshly loaded
 * chunks.</p>
 */
public final class WetHeightmap {
    public static final float FLAG_GROUND = 0f;
    public static final float FLAG_FLUID = 1f;
    public static final float FLAG_LEAVES = 2f;
    public static final float FLAG_UNKNOWN = 3f;
    private static final float NO_HEIGHT = -10000f;

    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private float[] data = new float[0];
    private float[] scratch = new float[0];
    private int size;
    private int originX;
    private int originZ;
    private int refreshRow;
    private boolean valid;
    private ClientWorld world;

    /** Rows [dirtyMin, dirtyMax] changed since the last upload; dirtyMin > dirtyMax when clean. */
    private int dirtyMin = Integer.MAX_VALUE;
    private int dirtyMax = Integer.MIN_VALUE;

    private int texture;
    private int textureSize;
    private FloatBuffer upload;

    /** Called every client tick while the effect is on. */
    public void update(ClientWorld world, double playerX, double playerZ, int radius, int rowsPerTick) {
        int newSize = ((2 * radius + 16) + 7) & ~7;
        int newOriginX = Math.floorDiv((int) Math.floor(playerX) - newSize / 2, 8) * 8;
        int newOriginZ = Math.floorDiv((int) Math.floor(playerZ) - newSize / 2, 8) * 8;
        if (world != this.world || !valid || newSize != size) {
            this.world = world;
            size = newSize;
            originX = newOriginX;
            originZ = newOriginZ;
            data = new float[size * size * 2];
            for (int row = 0; row < size; row++) {
                fillRow(row);
            }
            valid = true;
            markDirty(0, size - 1);
            return;
        }
        if (newOriginX != originX || newOriginZ != originZ) {
            shift(newOriginX, newOriginZ);
        }
        for (int i = 0; i < rowsPerTick; i++) {
            refreshRow = (refreshRow + 1) % size;
            if (fillRow(refreshRow)) {
                markDirty(refreshRow, refreshRow);
            }
        }
    }

    public void invalidate() {
        valid = false;
        world = null;
    }

    private void shift(int newOriginX, int newOriginZ) {
        int needed = size * size * 2;
        if (scratch.length != needed) {
            scratch = new float[needed];
        }
        float[] next = scratch;
        int dx = newOriginX - originX;
        int dz = newOriginZ - originZ;
        float[] old = data;
        data = next;
        scratch = old;
        int oldOriginX = originX;
        int oldOriginZ = originZ;
        originX = newOriginX;
        originZ = newOriginZ;
        for (int row = 0; row < size; row++) {
            int oldRow = row + dz;
            for (int col = 0; col < size; col++) {
                int oldCol = col + dx;
                int i = (row * size + col) * 2;
                if (oldRow >= 0 && oldRow < size && oldCol >= 0 && oldCol < size) {
                    int j = (oldRow * size + oldCol) * 2;
                    next[i] = old[j];
                    next[i + 1] = old[j + 1];
                } else {
                    fillColumn(i, originX + col, originZ + row);
                }
            }
        }
        if (oldOriginX != originX || oldOriginZ != originZ) {
            markDirty(0, size - 1);
        }
    }

    /** Re-reads one row; true when anything changed. */
    private boolean fillRow(int row) {
        boolean changed = false;
        int z = originZ + row;
        for (int col = 0; col < size; col++) {
            int i = (row * size + col) * 2;
            float h = data[i];
            float f = data[i + 1];
            fillColumn(i, originX + col, z);
            changed |= h != data[i] || f != data[i + 1];
        }
        return changed;
    }

    private void fillColumn(int index, int x, int z) {
        if (world == null || !world.getChunkManager().isChunkLoaded(x >> 4, z >> 4)) {
            data[index] = NO_HEIGHT;
            data[index + 1] = FLAG_UNKNOWN;
            return;
        }
        int top = world.getTopY(Heightmap.Type.MOTION_BLOCKING, x, z);
        if (top <= world.getBottomY()) {
            data[index] = NO_HEIGHT;
            data[index + 1] = FLAG_UNKNOWN;
            return;
        }
        BlockState state = world.getBlockState(cursor.set(x, top - 1, z));
        float flag = FLAG_GROUND;
        if (!state.getFluidState().isEmpty()) {
            flag = FLAG_FLUID;
        } else if (state.isIn(BlockTags.LEAVES)) {
            flag = FLAG_LEAVES;
        }
        data[index] = top;
        data[index + 1] = flag;
    }

    private void markDirty(int from, int to) {
        dirtyMin = Math.min(dirtyMin, from);
        dirtyMax = Math.max(dirtyMax, to);
    }

    // ------------------------------------------------------------------ queries (CPU)

    /** Top surface Y of a column, or NaN when unknown / outside the window. */
    public float height(int x, int z) {
        int col = x - originX;
        int row = z - originZ;
        if (!valid || col < 0 || row < 0 || col >= size || row >= size) {
            return Float.NaN;
        }
        int i = (row * size + col) * 2;
        return data[i + 1] == FLAG_UNKNOWN ? Float.NaN : data[i];
    }

    public float flag(int x, int z) {
        int col = x - originX;
        int row = z - originZ;
        if (!valid || col < 0 || row < 0 || col >= size || row >= size) {
            return FLAG_UNKNOWN;
        }
        return data[(row * size + col) * 2 + 1];
    }

    // ------------------------------------------------------------------ GL (render thread)

    /** Uploads changed rows; returns the texture id, or 0 when there is no data yet. */
    public int texture() {
        if (!valid) {
            return 0;
        }
        if (texture == 0 || textureSize != size) {
            if (texture != 0) {
                glDeleteTextures(texture);
            }
            texture = glGenTextures();
            textureSize = size;
            glBindTexture(GL_TEXTURE_2D, texture);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, 0);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_RG32F, size, size, 0, GL_RG, GL_FLOAT, 0L);
            markDirty(0, size - 1);
        }
        if (dirtyMin <= dirtyMax) {
            int rows = dirtyMax - dirtyMin + 1;
            int floats = rows * size * 2;
            if (upload == null || upload.capacity() < floats) {
                if (upload != null) {
                    MemoryUtil.memFree(upload);
                }
                upload = MemoryUtil.memAllocFloat(size * size * 2);
            }
            upload.clear();
            upload.put(data, dirtyMin * size * 2, floats);
            upload.flip();
            glBindTexture(GL_TEXTURE_2D, texture);
            glPixelStorei(GL_UNPACK_ALIGNMENT, 4);
            glPixelStorei(GL_UNPACK_ROW_LENGTH, 0);
            glPixelStorei(GL_UNPACK_SKIP_PIXELS, 0);
            glPixelStorei(GL_UNPACK_SKIP_ROWS, 0);
            glTexSubImage2D(GL_TEXTURE_2D, 0, 0, dirtyMin, size, rows, GL_RG, GL_FLOAT, upload);
            dirtyMin = Integer.MAX_VALUE;
            dirtyMax = Integer.MIN_VALUE;
        }
        return texture;
    }

    public int size() {
        return size;
    }

    public int originX() {
        return originX;
    }

    public int originZ() {
        return originZ;
    }
}
