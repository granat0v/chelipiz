package aquamarine.aquamarine2.client.render.gl;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Snapshot / restore of every piece of OpenGL state that NanoVG and our own blur passes touch.
 * <p>
 * Minecraft 1.21.11 caches a lot of GL state on the Java side ({@code GlStateManager}: blend, depth, cull,
 * scissor, colour mask, bound textures, active texture unit, framebuffers ...). Because we restore the exact
 * values that were live before we started, those caches stay valid and vanilla rendering is not affected.
 */
public final class GlStateBackup {
    private int program;
    private int vertexArray;
    private int arrayBuffer;
    private int pixelUnpackBuffer;
    private int uniformBuffer;
    private int uniformBuffer0;
    private long uniformBuffer0Start;
    private long uniformBuffer0Size;
    private int activeTexture;
    /**
     * Texture units our passes use: 0..1 (blur, liquid glass), 2 (wet ground heights), up to 9 (hand chams: 9 = its bounds).
     */
    private static final int UNITS = 10;
    private final int[] textures = new int[UNITS];
    private final int[] samplers = new int[UNITS];
    private int drawFramebuffer;
    private int readFramebuffer;

    private final int[] viewport = new int[4];
    private final int[] scissorBox = new int[4];
    private final int[] colorMask = new int[4];

    private boolean blend;
    private boolean cullFace;
    private boolean depthTest;
    private boolean scissorTest;
    private boolean stencilTest;
    private int depthMask;
    private int depthFunc;

    private int blendSrcRgb;
    private int blendDstRgb;
    private int blendSrcAlpha;
    private int blendDstAlpha;
    private int blendEquationRgb;
    private int blendEquationAlpha;

    private int cullFaceMode;
    private int frontFace;

    private int stencilFunc;
    private int stencilRef;
    private int stencilValueMask;
    private int stencilWriteMask;
    private int stencilFail;
    private int stencilPassDepthFail;
    private int stencilPassDepthPass;

    private int unpackAlignment;
    private int unpackRowLength;
    private int unpackSkipPixels;
    private int unpackSkipRows;

    private int stencilBackFunc;
    private int stencilBackRef;
    private int stencilBackValueMask;
    private int stencilBackWriteMask;
    private int stencilBackFail;
    private int stencilBackPassDepthFail;
    private int stencilBackPassDepthPass;
    private int stencilClear;
    private int renderbuffer;
    private final float[] clearColor = new float[4];

    public void save() {
        program = glGetInteger(GL_CURRENT_PROGRAM);
        vertexArray = glGetInteger(GL_VERTEX_ARRAY_BINDING);
        arrayBuffer = glGetInteger(GL_ARRAY_BUFFER_BINDING);
        pixelUnpackBuffer = glGetInteger(GL_PIXEL_UNPACK_BUFFER_BINDING);
        uniformBuffer = glGetInteger(GL_UNIFORM_BUFFER_BINDING);
        uniformBuffer0 = glGetIntegeri(GL_UNIFORM_BUFFER_BINDING, 0);
        uniformBuffer0Start = glGetInteger64i(GL_UNIFORM_BUFFER_START, 0);
        uniformBuffer0Size = glGetInteger64i(GL_UNIFORM_BUFFER_SIZE, 0);

        activeTexture = glGetInteger(GL_ACTIVE_TEXTURE);
        for (int unit = 0; unit < UNITS; unit++) {
            glActiveTexture(GL_TEXTURE0 + unit);
            textures[unit] = glGetInteger(GL_TEXTURE_BINDING_2D);
            samplers[unit] = glGetInteger(GL_SAMPLER_BINDING);
        }
        glActiveTexture(activeTexture);

        drawFramebuffer = glGetInteger(GL_DRAW_FRAMEBUFFER_BINDING);
        readFramebuffer = glGetInteger(GL_READ_FRAMEBUFFER_BINDING);

        glGetIntegerv(GL_VIEWPORT, viewport);
        glGetIntegerv(GL_SCISSOR_BOX, scissorBox);
        glGetIntegerv(GL_COLOR_WRITEMASK, colorMask);

        blend = glIsEnabled(GL_BLEND);
        cullFace = glIsEnabled(GL_CULL_FACE);
        depthTest = glIsEnabled(GL_DEPTH_TEST);
        scissorTest = glIsEnabled(GL_SCISSOR_TEST);
        stencilTest = glIsEnabled(GL_STENCIL_TEST);
        depthMask = glGetInteger(GL_DEPTH_WRITEMASK);
        depthFunc = glGetInteger(GL_DEPTH_FUNC);

        blendSrcRgb = glGetInteger(GL_BLEND_SRC_RGB);
        blendDstRgb = glGetInteger(GL_BLEND_DST_RGB);
        blendSrcAlpha = glGetInteger(GL_BLEND_SRC_ALPHA);
        blendDstAlpha = glGetInteger(GL_BLEND_DST_ALPHA);
        blendEquationRgb = glGetInteger(GL_BLEND_EQUATION_RGB);
        blendEquationAlpha = glGetInteger(GL_BLEND_EQUATION_ALPHA);

        cullFaceMode = glGetInteger(GL_CULL_FACE_MODE);
        frontFace = glGetInteger(GL_FRONT_FACE);

        stencilFunc = glGetInteger(GL_STENCIL_FUNC);
        stencilRef = glGetInteger(GL_STENCIL_REF);
        stencilValueMask = glGetInteger(GL_STENCIL_VALUE_MASK);
        stencilWriteMask = glGetInteger(GL_STENCIL_WRITEMASK);
        stencilFail = glGetInteger(GL_STENCIL_FAIL);
        stencilPassDepthFail = glGetInteger(GL_STENCIL_PASS_DEPTH_FAIL);
        stencilPassDepthPass = glGetInteger(GL_STENCIL_PASS_DEPTH_PASS);

        unpackAlignment = glGetInteger(GL_UNPACK_ALIGNMENT);
        unpackRowLength = glGetInteger(GL_UNPACK_ROW_LENGTH);
        unpackSkipPixels = glGetInteger(GL_UNPACK_SKIP_PIXELS);
        unpackSkipRows = glGetInteger(GL_UNPACK_SKIP_ROWS);

        // NanoVG's stencil fills use separate front/back stencil ops.
        stencilBackFunc = glGetInteger(GL_STENCIL_BACK_FUNC);
        stencilBackRef = glGetInteger(GL_STENCIL_BACK_REF);
        stencilBackValueMask = glGetInteger(GL_STENCIL_BACK_VALUE_MASK);
        stencilBackWriteMask = glGetInteger(GL_STENCIL_BACK_WRITEMASK);
        stencilBackFail = glGetInteger(GL_STENCIL_BACK_FAIL);
        stencilBackPassDepthFail = glGetInteger(GL_STENCIL_BACK_PASS_DEPTH_FAIL);
        stencilBackPassDepthPass = glGetInteger(GL_STENCIL_BACK_PASS_DEPTH_PASS);
        stencilClear = glGetInteger(GL_STENCIL_CLEAR_VALUE);
        glGetFloatv(GL_COLOR_CLEAR_VALUE, clearColor);
        renderbuffer = glGetInteger(GL_RENDERBUFFER_BINDING);
    }

    public void restore() {
        glUseProgram(program);
        glBindVertexArray(vertexArray);
        glBindBuffer(GL_ARRAY_BUFFER, arrayBuffer);
        glBindBuffer(GL_PIXEL_UNPACK_BUFFER, pixelUnpackBuffer);
        if (uniformBuffer0 != 0 && uniformBuffer0Size > 0) {
            glBindBufferRange(GL_UNIFORM_BUFFER, 0, uniformBuffer0, uniformBuffer0Start, uniformBuffer0Size);
        } else {
            glBindBufferBase(GL_UNIFORM_BUFFER, 0, uniformBuffer0);
        }
        glBindBuffer(GL_UNIFORM_BUFFER, uniformBuffer);

        for (int unit = UNITS - 1; unit >= 0; unit--) {
            glActiveTexture(GL_TEXTURE0 + unit);
            glBindTexture(GL_TEXTURE_2D, textures[unit]);
            glBindSampler(unit, samplers[unit]);
        }
        glActiveTexture(activeTexture);

        glBindFramebuffer(GL_READ_FRAMEBUFFER, readFramebuffer);
        glBindFramebuffer(GL_DRAW_FRAMEBUFFER, drawFramebuffer);

        glViewport(viewport[0], viewport[1], viewport[2], viewport[3]);
        glScissor(scissorBox[0], scissorBox[1], scissorBox[2], scissorBox[3]);
        glColorMask(colorMask[0] != 0, colorMask[1] != 0, colorMask[2] != 0, colorMask[3] != 0);

        setCapability(GL_BLEND, blend);
        setCapability(GL_CULL_FACE, cullFace);
        setCapability(GL_DEPTH_TEST, depthTest);
        setCapability(GL_SCISSOR_TEST, scissorTest);
        setCapability(GL_STENCIL_TEST, stencilTest);
        glDepthMask(depthMask != 0);
        glDepthFunc(depthFunc);

        glBlendEquationSeparate(blendEquationRgb, blendEquationAlpha);
        glBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);

        glCullFace(cullFaceMode);
        glFrontFace(frontFace);

        glStencilFuncSeparate(GL_FRONT, stencilFunc, stencilRef, stencilValueMask);
        glStencilMaskSeparate(GL_FRONT, stencilWriteMask);
        glStencilOpSeparate(GL_FRONT, stencilFail, stencilPassDepthFail, stencilPassDepthPass);
        glStencilFuncSeparate(GL_BACK, stencilBackFunc, stencilBackRef, stencilBackValueMask);
        glStencilMaskSeparate(GL_BACK, stencilBackWriteMask);
        glStencilOpSeparate(GL_BACK, stencilBackFail, stencilBackPassDepthFail, stencilBackPassDepthPass);
        glClearStencil(stencilClear);
        glClearColor(clearColor[0], clearColor[1], clearColor[2], clearColor[3]);
        glBindRenderbuffer(GL_RENDERBUFFER, renderbuffer);

        glPixelStorei(GL_UNPACK_ALIGNMENT, unpackAlignment);
        glPixelStorei(GL_UNPACK_ROW_LENGTH, unpackRowLength);
        glPixelStorei(GL_UNPACK_SKIP_PIXELS, unpackSkipPixels);
        glPixelStorei(GL_UNPACK_SKIP_ROWS, unpackSkipRows);
    }

    /**
     * Puts the pipeline into a neutral state that NanoVG / fullscreen passes expect.
     */
    public static void neutral() {
        glBindBuffer(GL_PIXEL_UNPACK_BUFFER, 0);
        glActiveTexture(GL_TEXTURE0);
        glBindSampler(0, 0);
        glDisable(GL_SCISSOR_TEST);
        glDisable(GL_DEPTH_TEST);
        glDisable(GL_STENCIL_TEST);
        glDisable(GL_CULL_FACE);
        glColorMask(true, true, true, true);
        glPixelStorei(GL_UNPACK_ALIGNMENT, 4);
        glPixelStorei(GL_UNPACK_ROW_LENGTH, 0);
        glPixelStorei(GL_UNPACK_SKIP_PIXELS, 0);
        glPixelStorei(GL_UNPACK_SKIP_ROWS, 0);
    }

    private static void setCapability(int cap, boolean enabled) {
        if (enabled) {
            glEnable(cap);
        } else {
            glDisable(cap);
        }
    }
}
