package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.DoubleBuffer;
import java.nio.IntBuffer;

/** Compile-time stub of LWJGL GL11 (signatures match LWJGL 3). */
public final class GL11 {
    private GL11() {}

    public static final int GL_FALSE = 0;
    public static final int GL_TRUE = 1;
    public static final int GL_BYTE = 0x1400;
    public static final int GL_UNSIGNED_BYTE = 0x1401;
    public static final int GL_SHORT = 0x1402;
    public static final int GL_UNSIGNED_SHORT = 0x1403;
    public static final int GL_INT = 0x1404;
    public static final int GL_UNSIGNED_INT = 0x1405;
    public static final int GL_FLOAT = 0x1406;
    public static final int GL_DOUBLE = 0x140A;
    public static final int GL_HALF_FLOAT = 0x140B;
    public static final int GL_DEPTH_COMPONENT = 0x1902;
    public static final int GL_RED = 0x1903;
    public static final int GL_GREEN = 0x1904;
    public static final int GL_BLUE = 0x1905;
    public static final int GL_ALPHA = 0x1906;
    public static final int GL_RGB = 0x1907;
    public static final int GL_RGBA = 0x1908;
    public static final int GL_BGR = 0x80E0;
    public static final int GL_BGRA = 0x80E1;
    public static final int GL_RGB8 = 0x8051;
    public static final int GL_RGBA8 = 0x8058;
    public static final int GL_RGBA16F = 0x881A;
    public static final int GL_RGB16F = 0x881B;
    public static final int GL_LINE_LOOP = 0x0002;
    public static final int GL_LINE_STRIP = 0x0003;
    public static final int GL_TRIANGLES = 0x0004;
    public static final int GL_TRIANGLE_STRIP = 0x0005;
    public static final int GL_TRIANGLE_FAN = 0x0006;
    public static final int GL_LINES = 0x0001;
    public static final int GL_NEVER = 0x0200;
    public static final int GL_LESS = 0x0201;
    public static final int GL_EQUAL = 0x0202;
    public static final int GL_LEQUAL = 0x0203;
    public static final int GL_GREATER = 0x0204;
    public static final int GL_NOTEQUAL = 0x0205;
    public static final int GL_GEQUAL = 0x0206;
    public static final int GL_ALWAYS = 0x0207;
    public static final int GL_ZERO = 0;
    public static final int GL_ONE = 1;
    public static final int GL_SRC_COLOR = 0x0300;
    public static final int GL_ONE_MINUS_SRC_COLOR = 0x0301;
    public static final int GL_SRC_ALPHA = 0x0302;
    public static final int GL_ONE_MINUS_SRC_ALPHA = 0x0303;
    public static final int GL_DST_ALPHA = 0x0304;
    public static final int GL_ONE_MINUS_DST_ALPHA = 0x0305;
    public static final int GL_DST_COLOR = 0x0306;
    public static final int GL_ONE_MINUS_DST_COLOR = 0x0307;
    public static final int GL_SRC_ALPHA_SATURATE = 0x0308;
    public static final int GL_FRONT = 0x0404;
    public static final int GL_BACK = 0x0405;
    public static final int GL_FRONT_LEFT = 0x0400;
    public static final int GL_FRONT_RIGHT = 0x0401;
    public static final int GL_BACK_LEFT = 0x0402;
    public static final int GL_BACK_RIGHT = 0x0403;
    public static final int GL_INVALID_ENUM = 0x0500;
    public static final int GL_INVALID_VALUE = 0x0501;
    public static final int GL_INVALID_OPERATION = 0x0502;
    public static final int GL_OUT_OF_MEMORY = 0x0505;
    public static final int GL_NO_ERROR = 0;
    public static final int GL_CW = 0x0900;
    public static final int GL_CCW = 0x0901;
    public static final int GL_POINT_SIZE = 0x0B11;
    public static final int GL_LINE_WIDTH = 0x0B21;
    public static final int GL_CULL_FACE = 0x0B44;
    public static final int GL_DEPTH_TEST = 0x0B71;
    public static final int GL_STENCIL_TEST = 0x0B90;
    public static final int GL_BLEND = 0x0BE2;
    public static final int GL_SCISSOR_TEST = 0x0C11;
    public static final int GL_UNPACK_ALIGNMENT = 0x0CF5;
    public static final int GL_PACK_ALIGNMENT = 0x0D05;
    public static final int GL_UNPACK_ROW_LENGTH = 0x0CF2;
    public static final int GL_UNPACK_SKIP_ROWS = 0x0CF3;
    public static final int GL_UNPACK_SKIP_PIXELS = 0x0CF4;
    public static final int GL_PACK_ROW_LENGTH = 0x0D02;
    public static final int GL_PACK_SKIP_ROWS = 0x0D06;
    public static final int GL_PACK_SKIP_PIXELS = 0x0D07;
    public static final int GL_TEXTURE_2D = 0x0DE1;
    public static final int GL_DONT_CARE = 0x1100;
    public static final int GL_FASTEST = 0x1101;
    public static final int GL_NICEST = 0x1102;
    public static final int GL_NEAREST = 0x2600;
    public static final int GL_LINEAR = 0x2601;
    public static final int GL_NEAREST_MIPMAP_NEAREST = 0x2700;
    public static final int GL_LINEAR_MIPMAP_NEAREST = 0x2701;
    public static final int GL_NEAREST_MIPMAP_LINEAR = 0x2702;
    public static final int GL_LINEAR_MIPMAP_LINEAR = 0x2703;
    public static final int GL_TEXTURE_MAG_FILTER = 0x2800;
    public static final int GL_TEXTURE_MIN_FILTER = 0x2801;
    public static final int GL_TEXTURE_WRAP_S = 0x2802;
    public static final int GL_TEXTURE_WRAP_T = 0x2803;
    public static final int GL_REPEAT = 0x2901;
    public static final int GL_COLOR_BUFFER_BIT = 0x00004000;
    public static final int GL_DEPTH_BUFFER_BIT = 0x00000100;
    public static final int GL_STENCIL_BUFFER_BIT = 0x00000400;
    public static final int GL_VIEWPORT = 0x0BA2;
    public static final int GL_MODELVIEW_MATRIX = 0x0BA6;
    public static final int GL_PROJECTION_MATRIX = 0x0BA7;
    public static final int GL_PROJECTION = 0x1701;
    public static final int GL_MODELVIEW = 0x1700;
    public static final int GL_KEEP = 0x1E00;
    public static final int GL_REPLACE = 0x1E01;
    public static final int GL_INCR = 0x1E02;
    public static final int GL_DECR = 0x1E03;
    public static final int GL_VENDOR = 0x1F00;
    public static final int GL_RENDERER = 0x1F01;
    public static final int GL_VERSION = 0x1F02;
    public static final int GL_EXTENSIONS = 0x1F03;
    public static final int GL_MAX_TEXTURE_SIZE = 0x0D33;
    public static final int GL_MAX_VIEWPORT_DIMS = 0x0D3A;
    public static final int GL_SUBPIXEL_BITS = 0x0D50;
    public static final int GL_RED_BITS = 0x0D52;
    public static final int GL_GREEN_BITS = 0x0D53;
    public static final int GL_BLUE_BITS = 0x0D54;
    public static final int GL_ALPHA_BITS = 0x0D55;
    public static final int GL_DEPTH_BITS = 0x0D56;
    public static final int GL_STENCIL_BITS = 0x0D57;
    public static final int GL_UNPACK_CLIENT_STORAGE_APPLE = 0x85BF;
    public static final int GL_TEXTURE_COMPARE_MODE = 0x884C;
    public static final int GL_TEXTURE_COMPARE_FUNC = 0x884D;
    public static final int GL_COMPARE_REF_TO_TEXTURE = 0x884E;
    public static final int GL_ARRAY_BUFFER = 0x8892;
    public static final int GL_READ_BUFFER = 0x0C02;
    public static final int GL_WRITE_ONLY = 0x88B9;
    public static final int GL_READ_ONLY = 0x88B8;
    public static final int GL_READ_WRITE = 0x88BA;
    public static final int GL_PIXEL_PACK_BUFFER = 0x88EB;
    public static final int GL_PIXEL_UNPACK_BUFFER = 0x88EC;
    public static final int GL_STREAM_DRAW = 0x88E0;
    public static final int GL_STREAM_READ = 0x88E1;
    public static final int GL_STREAM_COPY = 0x88E2;
    public static final int GL_STATIC_DRAW = 0x88E4;
    public static final int GL_STATIC_READ = 0x88E5;
    public static final int GL_STATIC_COPY = 0x88E6;
    public static final int GL_DYNAMIC_DRAW = 0x88E8;
    public static final int GL_DYNAMIC_READ = 0x88E9;
    public static final int GL_DYNAMIC_COPY = 0x88EA;
    public static final int GL_SAMPLES = 0x80A9;
    public static final int GL_MULTISAMPLE = 0x809D;
    public static final int GL_R8 = 0x8229;
    public static final int GL_R16 = 0x822A;
    public static final int GL_RG8 = 0x822B;
    public static final int GL_RG16F = 0x822F;
    public static final int GL_R32F = 0x822E;
    public static final int GL_RG32F = 0x8230;
    public static final int GL_RGBA32F = 0x8814;
    public static final int GL_RGB32F = 0x8815;
    public static final int GL_RGBA16 = 0x805B;
    public static final int GL_DEPTH_COMPONENT16 = 0x81A5;
    public static final int GL_DEPTH_COMPONENT24 = 0x81A6;
    public static final int GL_DEPTH_COMPONENT32 = 0x81A7;
    public static final int GL_DEPTH_COMPONENT32F = 0x8CAC;
    public static final int GL_DEPTH24_STENCIL8 = 0x88F0;
    public static final int GL_DEPTH32F_STENCIL8 = 0x8CAD;
    public static final int GL_NONE = 0;
    public static final int GL_FRAMEBUFFER = 0x8D40;
    public static final int GL_READ_FRAMEBUFFER = 0x8CA8;
    public static final int GL_DRAW_FRAMEBUFFER = 0x8CA9;
    public static final int GL_RENDERBUFFER = 0x8D41;
    public static final int GL_COLOR_ATTACHMENT0 = 0x8CE0;
    public static final int GL_COLOR_ATTACHMENT1 = 0x8CE1;
    public static final int GL_DEPTH_ATTACHMENT = 0x8D00;
    public static final int GL_STENCIL_ATTACHMENT = 0x8D20;
    public static final int GL_DEPTH_STENCIL_ATTACHMENT = 0x821A;
    public static final int GL_FRAMEBUFFER_COMPLETE = 0x8CD5;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT = 0x8CD6;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT = 0x8CD7;
    public static final int GL_FRAMEBUFFER_UNSUPPORTED = 0x8CDD;
    public static final int GL_FRAMEBUFFER_UNDEFINED = 0x8219;
    public static final int GL_FRAMEBUFFER_BINDING = 0x8CA6;
    public static final int GL_DRAW_FRAMEBUFFER_BINDING = 0x8CA6;
    public static final int GL_READ_FRAMEBUFFER_BINDING = 0x8CA7;
    public static final int GL_MAX_RENDERBUFFER_SIZE = 0x84E8;
    public static final int GL_VERTEX_ARRAY_BINDING = 0x85B5;
    public static final int GL_LINE_SMOOTH = 0x0B20;
    public static final int GL_LINE_SMOOTH_HINT = 0x0C52;
    public static final int GL_POLYGON_SMOOTH = 0x0B41;
    public static final int GL_POLYGON_OFFSET_FILL = 0x8037;
    public static final int GL_POLYGON_OFFSET_FACTOR = 0x8038;
    public static final int GL_POLYGON_OFFSET_UNITS = 0x2A00;
    public static final int GL_TEXTURE_BINDING_2D = 0x8069;
    public static final int GL_TEXTURE_BINDING_3D = 0x806A;
    public static final int GL_TEXTURE_BINDING_1D = 0x8068;
    public static final int GL_TEXTURE_3D = 0x806F;
    public static final int GL_TEXTURE_1D = 0x0DE0;
    public static final int GL_DEPTH_STENCIL = 0x84F9;
    public static final int GL_UNSIGNED_INT_24_8 = 0x84FA;
    public static final int GL_BGRA8 = 0x93A1;
    public static final int GL_SRGB = 0x8C40;
    public static final int GL_SRGB_ALPHA = 0x8C42;
    public static final int GL_SRGB8 = 0x8C41;
    public static final int GL_SRGB8_ALPHA8 = 0x8C43;
    public static final int GL_MAX_COLOR_ATTACHMENTS = 0x8CDF;
    public static final int GL_MAX_SAMPLES = 0x8D57;
    public static final int GL_CLAMP_TO_BORDER = 0x812D;
    public static final int GL_CLAMP_TO_EDGE = 0x812F;
    public static final int GL_MIRRORED_REPEAT = 0x8370;
    public static final int GL_TEXTURE_MIN_LOD = 0x813A;
    public static final int GL_TEXTURE_MAX_LOD = 0x813B;
    public static final int GL_TEXTURE_BASE_LEVEL = 0x813C;
    public static final int GL_TEXTURE_MAX_LEVEL = 0x813D;
    public static final int GL_TEXTURE_WRAP_R = 0x8072;
    public static final int GL_MAJOR_VERSION = 0x821B;
    public static final int GL_MINOR_VERSION = 0x821C;
    public static final int GL_NUM_EXTENSIONS = 0x821D;
    public static final int GL_CONTEXT_FLAGS = 0x821E;
    public static final int GL_CONTEXT_PROFILE_MASK = 0x9126;
    public static final int GL_CONTEXT_CORE_PROFILE_BIT = 0x00000001;
    public static final int GL_CONTEXT_COMPATIBILITY_PROFILE_BIT = 0x00000002;
    public static final int GL_CONTEXT_FLAG_DEBUG_BIT = 0x00000002;
    public static final int GL_STACK_OVERFLOW = 0x0503;
    public static final int GL_STACK_UNDERFLOW = 0x0504;
    public static final int GL_INVALID_FRAMEBUFFER_OPERATION = 0x0506;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_COLOR_ENCODING = 0x8210;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_COMPONENT_TYPE = 0x8211;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_RED_SIZE = 0x8212;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_GREEN_SIZE = 0x8213;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_BLUE_SIZE = 0x8214;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_ALPHA_SIZE = 0x8215;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_DEPTH_SIZE = 0x8216;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_STENCIL_SIZE = 0x8217;
    public static final int GL_FRAMEBUFFER_DEFAULT = 0x8218;
    public static final int GL_STEREO = 0x0C33;
    public static final int GL_MAX_TEXTURE_MAX_ANISOTROPY = 0x84FF;
    public static final int GL_TEXTURE_MAX_ANISOTROPY = 0x84FE;
    public static final int GL_MAX_ARRAY_TEXTURE_LAYERS = 0x88FF;
    public static final int GL_TEXTURE_2D_MULTISAMPLE = 0x9100;
    public static final int GL_READ_ONLY_ = 0x88B8;
    public static final int GL_ARRAY_BUFFER_BINDING = 0x8894;
    public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING = 0x8895;
    public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING = 0x889F;
    public static final int GL_MAX_VERTEX_ATTRIBS = 0x8869;
    public static final int GL_MAX_TEXTURE_IMAGE_UNITS = 0x8872;
    public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS = 0x8B4D;
    public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS = 0x8B4A;
    public static final int GL_MAX_VARYING_COMPONENTS = 0x8B4B;
    public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS = 0x8B4C;
    public static final int GL_MAX_FRAGMENT_UNIFORM_COMPONENTS = 0x8B49;
    public static final int GL_MAX_TEXTURE_COORDS = 0x8871;
    public static final int GL_VERTEX_SHADER = 0x8B31;
    public static final int GL_FRAGMENT_SHADER = 0x8B30;
    public static final int GL_GEOMETRY_SHADER = 0x8DD9;
    public static final int GL_COMPILE_STATUS = 0x8B81;
    public static final int GL_LINK_STATUS = 0x8B82;
    public static final int GL_VALIDATE_STATUS = 0x8B83;
    public static final int GL_DELETE_STATUS = 0x8B80;
    public static final int GL_INFO_LOG_LENGTH = 0x8B84;
    public static final int GL_ATTACHED_SHADERS = 0x8B85;
    public static final int GL_ACTIVE_UNIFORMS = 0x8B86;
    public static final int GL_ACTIVE_UNIFORM_MAX_LENGTH = 0x8B87;
    public static final int GL_ACTIVE_ATTRIBUTES = 0x8B89;
    public static final int GL_ACTIVE_ATTRIBUTE_MAX_LENGTH = 0x8B8A;
    public static final int GL_SHADING_LANGUAGE_VERSION = 0x8B8C;
    public static final int GL_CURRENT_PROGRAM = 0x8B8D;
    public static final int GL_SHADER_TYPE = 0x8B4F;
    public static final int GL_SHADER_BINARY_FORMATS = 0x8DF8;
    public static final int GL_NUM_SHADER_BINARY_FORMATS = 0x8DF9;
    public static final int GL_FLOAT_VEC2 = 0x8B50;
    public static final int GL_FLOAT_VEC3 = 0x8B51;
    public static final int GL_FLOAT_VEC4 = 0x8B52;
    public static final int GL_INT_VEC2 = 0x8B53;
    public static final int GL_INT_VEC3 = 0x8B54;
    public static final int GL_INT_VEC4 = 0x8B55;
    public static final int GL_BOOL = 0x8B56;
    public static final int GL_FLOAT_MAT2 = 0x8B5A;
    public static final int GL_FLOAT_MAT3 = 0x8B5B;
    public static final int GL_FLOAT_MAT4 = 0x8B5C;
    public static final int GL_SAMPLER_2D = 0x8B5E;
    public static final int GL_SAMPLER_3D = 0x8B5F;
    public static final int GL_SAMPLER_CUBE = 0x8B60;
    public static final int GL_SAMPLER_2D_SHADOW = 0x8B62;
    public static final int GL_TEXTURE0 = 0x84C0;
    public static final int GL_TEXTURE1 = 0x84C1;
    public static final int GL_TEXTURE2 = 0x84C2;
    public static final int GL_TEXTURE3 = 0x84C3;
    public static final int GL_ACTIVE_TEXTURE = 0x84E0;
    public static final int GL_R11F_G11F_B10F = 0x8C3A;
    public static final int GL_RGB9_E5 = 0x8C3D;
    public static final int GL_RGBA32UI = 0x8D70;
    public static final int GL_RASTERIZER_DISCARD = 0x8C89;
    public static final int GL_COPY_READ_BUFFER = 0x8F36;
    public static final int GL_COPY_WRITE_BUFFER = 0x8F37;
    public static final int GL_QUERY_RESULT = 0x8866;
    public static final int GL_QUERY_RESULT_AVAILABLE = 0x8867;
    public static final int GL_CURRENT_QUERY = 0x8865;
    public static final int GL_QUERY_COUNTER_BITS = 0x8864;
    public static final int GL_MAX_CUBE_MAP_TEXTURE_SIZE = 0x851C;
    public static final int GL_TEXTURE_CUBE_MAP = 0x8513;
    public static final int GL_TEXTURE_BINDING_CUBE_MAP = 0x8514;
    public static final int GL_TEXTURE_CUBE_MAP_SEAMLESS = 0x884F;
    public static final int GL_PROXY_TEXTURE_CUBE_MAP = 0x851B;
    public static final int GL_TEXTURE_CUBE_MAP_POSITIVE_X = 0x8515;
    public static final int GL_TEXTURE_CUBE_MAP_NEGATIVE_X = 0x8516;
    public static final int GL_TEXTURE_CUBE_MAP_POSITIVE_Y = 0x8517;
    public static final int GL_TEXTURE_CUBE_MAP_NEGATIVE_Y = 0x8518;
    public static final int GL_TEXTURE_CUBE_MAP_POSITIVE_Z = 0x8519;
    public static final int GL_TEXTURE_CUBE_MAP_NEGATIVE_Z = 0x851A;
    public static final int GL_MAX_3D_TEXTURE_SIZE = 0x8073;
    public static final int GL_UNPACK_SKIP_IMAGES = 0x806D;
    public static final int GL_UNPACK_IMAGE_HEIGHT = 0x806E;
    public static final int GL_PACK_SKIP_IMAGES = 0x806B;
    public static final int GL_PACK_IMAGE_HEIGHT = 0x806C;
    public static final int GL_MAX_DEPTH_TEXTURE_SAMPLES = 0x910F;
    public static final int GL_MAX_COLOR_TEXTURE_SAMPLES = 0x910E;
    public static final int GL_MAX_INTEGER_SAMPLES = 0x9113;
    public static final int GL_TEXTURE_SAMPLES = 0x9106;
    public static final int GL_TEXTURE_FIXED_SAMPLE_LOCATIONS = 0x9107;
    public static final int GL_TEXTURE_RED_SIZE = 0x805C;
    public static final int GL_TEXTURE_GREEN_SIZE = 0x805D;
    public static final int GL_TEXTURE_BLUE_SIZE = 0x805E;
    public static final int GL_TEXTURE_ALPHA_SIZE = 0x805F;
    public static final int GL_TEXTURE_DEPTH_SIZE = 0x8056;
    public static final int GL_TEXTURE_STENCIL_SIZE = 0x88F1;
    public static final int GL_R8I = 0x8231;
    public static final int GL_R8UI = 0x8232;
    public static final int GL_RGBA8I = 0x8D82;
    public static final int GL_RGBA8UI = 0x8D7C;
    public static final int GL_RGB8I = 0x8D8F;
    public static final int GL_RGB8UI = 0x8D7D;
    public static final int GL_R16F = 0x822D;
    public static final int GL_R32UI = 0x8236;
    public static final int GL_R32I = 0x8235;
    public static final int GL_RG16UI = 0x823A;
    public static final int GL_RG16I = 0x8239;
    public static final int GL_RG32UI = 0x823C;
    public static final int GL_RG32I = 0x823B;
    public static final int GL_RGBA16UI = 0x8D76;
    public static final int GL_RGBA16I = 0x8D78;
    public static final int GL_RGBA32I = 0x8D74;
    public static final int GL_RGB16UI = 0x8D77;
    public static final int GL_RGB16I = 0x8D79;
    public static final int GL_RGB32I = 0x8D75;
    public static final int GL_RGB32UI = 0x8D73;
    public static final int GL_MIN = 0x8007;
    public static final int GL_MAX = 0x8008;
    public static final int GL_FUNC_ADD = 0x8006;
    public static final int GL_FUNC_SUBTRACT = 0x800A;
    public static final int GL_FUNC_REVERSE_SUBTRACT = 0x800B;
    public static final int GL_BUFFER_MAP_POINTER = 0x88BD;
    public static final int GL_TABLE_TOO_LARGE = 0x8031;
    public static final int GL_CONTEXT_RELEASE_BEHAVIOR = 0x82FB;
    public static final int GL_CONTEXT_RELEASE_BEHAVIOR_FLUSH = 0x82FC;
    public static final int GL_LOSE_CONTEXT_ON_RESET = 0x8252;
    public static final int GL_GUILTY_CONTEXT_RESET = 0x8253;
    public static final int GL_INNOCENT_CONTEXT_RESET = 0x8254;
    public static final int GL_UNKNOWN_CONTEXT_RESET = 0x8255;
    public static final int GL_RESET_NOTIFICATION_STRATEGY = 0x8256;
    public static final int GL_NO_RESET_NOTIFICATION = 0x8261;
    public static final int GL_CONTEXT_ROBUST_ACCESS = 0x90F3;
    public static final int GL_COLOR_ENCODING = 0x1090;
    public static final int GL_MAX_TEXTURE_LOD_BIAS = 0x84FD;
    public static final int GL_MAX_ANISOTROPY = 0x84FF;
    public static final int GL_TEXTURE_LOD_BIAS = 0x8501;
    public static final int GL_GENERATE_MIPMAP_HINT = 0x8192;
    public static final int GL_GENERATE_MIPMAP = 0x8191;
    public static final int GL_TEXTURE_COMPARE_MODE_ARB = 0x884C;
    public static final int GL_ARRAY_BUFFER_ARB = 0x8892;
    public static final int GL_STATIC_DRAW_ARB = 0x88E4;
    public static final int GL_DYNAMIC_DRAW_ARB = 0x88E8;
    public static final int GL_FRAGMENT_SHADER_ARB = 0x8B30;
    public static final int GL_VERTEX_SHADER_ARB = 0x8B31;
    public static final int GL_COMPILE_STATUS_ARB = 0x8B81;
    public static final int GL_LINK_STATUS_ARB = 0x8B82;
    public static final int GL_INFO_LOG_LENGTH_ARB = 0x8B84;
    public static final int GL_SHADING_LANGUAGE_VERSION_ARB = 0x8B8C;
    public static final int GL_CURRENT_PROGRAM_ARB = 0x8B8D;
    public static final int GL_FRAMEBUFFER_ARB = 0x8D40;
    public static final int GL_RENDERBUFFER_ARB = 0x8D41;
    public static final int GL_COLOR_ATTACHMENT0_ARB = 0x8CE0;
    public static final int GL_FRAMEBUFFER_COMPLETE_ARB = 0x8CD5;
    public static final int GL_FRAMEBUFFER_BINDING_ARB = 0x8CA6;
    public static final int GL_MAX_COLOR_ATTACHMENTS_ARB = 0x8CDF;
    public static final int GL_MAX_SAMPLES_ARB = 0x8D57;
    public static final int GL_INVALID_FRAMEBUFFER_OPERATION_ARB = 0x0506;
    public static final int GL_DEPTH_STENCIL_TEXTURE_MODE = 0x901F;
    public static final int GL_SRGB_DECODE_ARB = 0x8299;
    public static final int GL_FRAMEBUFFER_SRGB = 0x8DB9;
    public static final int GL_PACK_INVERT_MESA = 0x8758;
    public static final int GL_YCBCR_MESA = 0x8759;
    public static final int GL_2_BYTES = 0x1407;
    public static final int GL_3_BYTES = 0x1408;
    public static final int GL_4_BYTES = 0x1409;
    public static final int GL_UNSIGNED_BYTE_3_3_2 = 0x8032;
    public static final int GL_UNSIGNED_SHORT_4_4_4_4 = 0x8033;
    public static final int GL_UNSIGNED_SHORT_5_5_5_1 = 0x8034;
    public static final int GL_UNSIGNED_INT_8_8_8_8 = 0x8035;
    public static final int GL_UNSIGNED_INT_10_10_10_2 = 0x8036;
    public static final int GL_RESCALE_NORMAL = 0x803A;
    public static final int GL_ALPHA4 = 0x803B;
    public static final int GL_ALPHA8 = 0x803C;
    public static final int GL_ALPHA12 = 0x803D;
    public static final int GL_ALPHA16 = 0x803E;
    public static final int GL_LUMINANCE4 = 0x803F;
    public static final int GL_LUMINANCE8 = 0x8040;
    public static final int GL_LUMINANCE12 = 0x8041;
    public static final int GL_LUMINANCE16 = 0x8042;
    public static final int GL_LUMINANCE4_ALPHA4 = 0x8043;
    public static final int GL_LUMINANCE6_ALPHA2 = 0x8044;
    public static final int GL_LUMINANCE8_ALPHA8 = 0x8045;
    public static final int GL_LUMINANCE12_ALPHA4 = 0x8046;
    public static final int GL_LUMINANCE12_ALPHA12 = 0x8047;
    public static final int GL_LUMINANCE16_ALPHA16 = 0x8048;
    public static final int GL_INTENSITY = 0x8049;
    public static final int GL_INTENSITY4 = 0x804A;
    public static final int GL_INTENSITY8 = 0x804B;
    public static final int GL_INTENSITY12 = 0x804C;
    public static final int GL_INTENSITY16 = 0x804D;
    public static final int GL_RGB2 = 0x804E;
    public static final int GL_RGB4 = 0x804F;
    public static final int GL_RGB5 = 0x8050;
    public static final int GL_RGB10 = 0x8052;
    public static final int GL_RGB12 = 0x8053;
    public static final int GL_RGB16 = 0x8054;
    public static final int GL_RGBA2 = 0x8055;
    public static final int GL_RGBA4 = 0x8056;
    public static final int GL_RGB5_A1 = 0x8057;
    public static final int GL_RGB10_A2 = 0x8059;
    public static final int GL_RGBA12 = 0x805A;
    public static final int GL_LUMINANCE = 0x1909;
    public static final int GL_LUMINANCE_ALPHA = 0x190A;
    public static final int GL_POLYGON_SMOOTH_HINT = 0x0C53;
    public static final int GL_DONT_CARE_ = 0x1100;
    public static final int GL_FASTEST_ = 0x1101;
    public static final int GL_NICEST_ = 0x1102;
    public static final int GL_PERSPECTIVE_CORRECTION_HINT = 0x0C50;
    public static final int GL_POINT_SMOOTH_HINT = 0x0C51;
    public static final int GL_LINE_SMOOTH_HINT_ = 0x0C52;
    public static final int GL_POLYGON_SMOOTH_HINT_ = 0x0C53;
    public static final int GL_GENERATE_MIPMAP_HINT_ = 0x8192;
    public static final int GL_TEXTURE_COMPARE_SGIX = 0x819A;
    public static final int GL_GENERATE_MIPMAP_SGIS = 0x8191;
    public static final int GL_GENERATE_MIPMAP_HINT_SGIS = 0x8192;
    public static final int GL_DEFORMATIONS_MASK_SGIX = 0x8195;
    public static final int GL_FOG_FUNC_SGIS = 0x812A;
    public static final int GL_FOG_FUNC_POINTS_SGIX = 0x812B;
    public static final int GL_FRAGMENT_COLOR_MATERIAL_SGIX = 0x8349;
    public static final int GL_FRAGMENT_LIGHT_SGIX = 0x834C;
    public static final int GL_FRAMEZOOM_SGIX = 0x818B;
    public static final int GL_PIXEL_TEX_GEN_SGIX = 0x8139;
    public static final int GL_REFERENCE_PLANE_SGIX = 0x818D;
    public static final int GL_SHARED_TEXTURE_PALETTE_EXT = 0x81FB;
    public static final int GL_STENCIL_TAG_BITS_EXT = 0x88F3;
    public static final int GL_TEXTURE_MIN_CLAMP_SGIX = 0x836C;
    public static final int GL_TEXTURE_MAX_CLAMP_SGIX = 0x836D;
    public static final int GL_VERTEX_PRECLIP_SGIX = 0x83EE;
    public static final int GL_MAX_CLIPMAP_DEPTH_SGIX = 0x817D;
    public static final int GL_POST_COLOR_MATRIX_RED_SCALE_SGIX = 0x80CB;
    public static final int GL_POST_CONVOLUTION_RED_SCALE_SGIX = 0x80D3;
    public static final int GL_PIXEL_SUBSAMPLE_4444_SGIX = 0x8351;
    public static final int GL_PIXEL_SUBSAMPLE_2424_SGIX = 0x8352;
    public static final int GL_PIXEL_SUBSAMPLE_4242_SGIX = 0x8353;
    public static final int GL_YCRCB_SGIX = 0x8318;
    public static final int GL_COLOR_MATRIX_SGIX = 0x80B1;
    public static final int GL_DETAIL_TEXTURE_2D_SGIS = 0x8095;
    public static final int GL_LINEAR_DETAIL_SGIS = 0x8097;
    public static final int GL_FOG_OFFSET_SGIX = 0x8198;
    public static final int GL_IMAGE_CROP_SUNX = 0x81BA;
    public static final int GL_IMAGE_ROTATE_SUNX = 0x81BB;
    public static final int GL_IMAGE_TRANSLATE_SUNX = 0x81BC;
    public static final int GL_IMAGE_SCALE_SUNX = 0x81BD;
    public static final int GL_IMAGE_TRANSFORM_2D_SUNX = 0x81BE;
    public static final int GL_POST_IMAGE_TRANSFORM_COLOR_TABLE_SUNX = 0x81C6;
    public static final int GL_FILTER_COLOR_SGI = 0x81E6;
    public static final int GL_COLOR_TABLE_SGI = 0x80D0;
    public static final int GL_BGR_EXT = 0x80E0;
    public static final int GL_BGRA_EXT = 0x80E1;
    public static final int GL_NORMAL_MAP_ARB = 0x8511;
    public static final int GL_REFLECTION_MAP_ARB = 0x8512;
    public static final int GL_TEXTURE_CUBE_MAP_ARB = 0x8513;
    public static final int GL_TEXTURE_BINDING_CUBE_MAP_ARB = 0x8514;
    public static final int GL_PROXY_TEXTURE_CUBE_MAP_ARB = 0x851B;
    public static final int GL_MAX_CUBE_MAP_TEXTURE_SIZE_ARB = 0x851C;
    public static final int GL_COMPRESSED_ALPHA_ARB = 0x84E9;
    public static final int GL_COMPRESSED_LUMINANCE_ARB = 0x84EA;
    public static final int GL_COMPRESSED_LUMINANCE_ALPHA_ARB = 0x84EB;
    public static final int GL_COMPRESSED_INTENSITY_ARB = 0x84EC;
    public static final int GL_COMPRESSED_RGB_ARB = 0x84ED;
    public static final int GL_COMPRESSED_RGBA_ARB = 0x84EE;
    public static final int GL_TEXTURE_COMPRESSION_HINT_ARB = 0x84EF;
    public static final int GL_TEXTURE_COMPRESSED_IMAGE_SIZE_ARB = 0x86A0;
    public static final int GL_TEXTURE_NUM_COMPRESSED_FORMATS_ARB = 0x86A1;
    public static final int GL_TEXTURE_COMPRESSED_FORMATS_ARB = 0x86A2;
    public static final int GL_COMPRESSED_RED_ARB = 0x8225;
    public static final int GL_COMPRESSED_RG_ARB = 0x8226;
    public static final int GL_COMPRESSED_RGBA_BPTC_UNORM_ARB = 0x8E8C;
    public static final int GL_COMPRESSED_SRGB_ALPHA_BPTC_UNORM_ARB = 0x8E8D;
    public static final int GL_COMPRESSED_RGB_BPTC_SIGNED_FLOAT_ARB = 0x8E8E;
    public static final int GL_COMPRESSED_RGB_BPTC_UNSIGNED_FLOAT_ARB = 0x8E8F;
    public static final int GL_COMPRESSED_SRGB_S3TC_DXT1_EXT = 0x8C4C;
    public static final int GL_COMPRESSED_SRGB_ALPHA_S3TC_DXT1_EXT = 0x8C4D;
    public static final int GL_COMPRESSED_SRGB_ALPHA_S3TC_DXT3_EXT = 0x8C4E;
    public static final int GL_COMPRESSED_SRGB_ALPHA_S3TC_DXT5_EXT = 0x8C4F;
    public static final int GL_COMPRESSED_RGBA_S3TC_DXT1_EXT = 0x83F1;
    public static final int GL_COMPRESSED_RGBA_S3TC_DXT3_EXT = 0x83F2;
    public static final int GL_COMPRESSED_RGBA_S3TC_DXT5_EXT = 0x83F3;
    public static final int GL_COMPRESSED_LUMINANCE_LATC1_EXT = 0x8C70;
    public static final int GL_COMPRESSED_SIGNED_LUMINANCE_LATC1_EXT = 0x8C71;
    public static final int GL_COMPRESSED_LUMINANCE_ALPHA_LATC2_EXT = 0x8C72;
    public static final int GL_COMPRESSED_SIGNED_LUMINANCE_ALPHA_LATC2_EXT = 0x8C73;
    public static final int GL_COMPRESSED_RED_RGTC1_EXT = 0x8DBD;
    public static final int GL_COMPRESSED_SIGNED_RED_RGTC1_EXT = 0x8DBE;
    public static final int GL_COMPRESSED_RED_GREEN_RGTC2_EXT = 0x8DBF;
    public static final int GL_COMPRESSED_SIGNED_RED_GREEN_RGTC2_EXT = 0x8DC0;
    public static final int GL_ALPHA_TEST_SGIX = 0x809C;
    public static final int GL_FOG_FUNC_POINTS_SGIX_ = 0x812B;
    public static final int GL_DEFORMATIONS_MASK_SGIX_ = 0x8195;
    public static final int GL_MAX_DEFORMATION_ORDER_SGIX = 0x8197;
    public static final int GL_FOG_OFFSET_SGIX_ = 0x8198;
    public static final int GL_FOG_OFFSET_SGIX__ = 0x8198;
    public static final int GL_REFERENCE_PLANE_SGIX_ = 0x818D;
    public static final int GL_REFERENCE_PLANE_EQUATION_SGIX = 0x818E;
    public static final int GL_FOG_FUNC_SGIS_ = 0x812A;
    public static final int GL_FOG_FUNC_POINTS_SGIX___ = 0x812B;
    public static final int GL_TEXTURE_FOG_SGIX = 0x813A;
    public static final int GL_PIXEL_TEX_GEN_SGIX_ = 0x8139;
    public static final int GL_PIXEL_TEX_GEN_MODE_SGIX = 0x813F;
    public static final int GL_TEXTURE_MIN_CLAMPED_SGIX = 0x83D5;
    public static final int GL_TEXTURE_MAX_CLAMPED_SGIX = 0x83D6;
    public static final int GL_ALPHA_MIN_SGIX = 0x8308;
    public static final int GL_ALPHA_MAX_SGIX = 0x8309;
    public static final int GL_ASYNC_MARKER_SGIX = 0x8329;
    public static final int GL_ASYNC_HISTOGRAM_SGIX = 0x835C;
    public static final int GL_MAX_ASYNC_HISTOGRAM_SGIX = 0x835D;
    public static final int GL_ASYNC_TEX_IMAGE_SGIX = 0x835E;
    public static final int GL_ASYNC_DRAW_PIXELS_SGIX = 0x835F;
    public static final int GL_ASYNC_READ_PIXELS_SGIX = 0x8360;
    public static final int GL_MAX_ASYNC_TEX_IMAGE_SGIX = 0x835E;
    public static final int GL_MAX_ASYNC_DRAW_PIXELS_SGIX = 0x835F;
    public static final int GL_MAX_ASYNC_READ_PIXELS_SGIX = 0x8360;
    public static final int GL_MAX_ASYNC_TEX_IMAGE_SGIX_ = 0x835E;
    public static final int GL_MAX_ASYNC_DRAW_PIXELS_SGIX_ = 0x835F;
    public static final int GL_MAX_ASYNC_READ_PIXELS_SGIX_ = 0x8360;
    public static final int GL_VERTEX_PRECLIP_SGIX_ = 0x83EE;
    public static final int GL_VERTEX_PRECLIP_HINT_SGIX = 0x83EF;
    public static final int GL_MAX_CLIPMAP_DEPTH_SGIX_ = 0x817D;
    public static final int GL_MAX_CLIPMAP_VIRTUAL_DEPTH_SGIX = 0x817E;
    public static final int GL_TEXTURE_MIN_CLAMP_SGIX_ = 0x836C;
    public static final int GL_TEXTURE_MAX_CLAMP_SGIX_ = 0x836D;
    public static final int GL_MAX_COLOR_MATRIX_STACK_DEPTH_SGIX = 0x80B3;
    public static final int GL_COLOR_MATRIX_STACK_DEPTH_SGIX = 0x80B2;
    public static final int GL_POST_COLOR_MATRIX_BIAS_SGIX = 0x80B4;
    public static final int GL_POST_COLOR_MATRIX_GREEN_SCALE_SGIX = 0x80CC;
    public static final int GL_POST_COLOR_MATRIX_BLUE_SCALE_SGIX = 0x80CD;
    public static final int GL_POST_COLOR_MATRIX_ALPHA_SCALE_SGIX = 0x80CE;
    public static final int GL_POST_COLOR_MATRIX_RED_BIAS_SGIX = 0x80CF;
    public static final int GL_POST_COLOR_MATRIX_GREEN_BIAS_SGIX = 0x80D0;
    public static final int GL_POST_COLOR_MATRIX_BLUE_BIAS_SGIX = 0x80D1;
    public static final int GL_POST_COLOR_MATRIX_ALPHA_BIAS_SGIX = 0x80D2;
    public static final int GL_POST_CONVOLUTION_GREEN_SCALE_SGIX = 0x80D4;
    public static final int GL_POST_CONVOLUTION_BLUE_SCALE_SGIX = 0x80D5;
    public static final int GL_POST_CONVOLUTION_ALPHA_SCALE_SGIX = 0x80D6;
    public static final int GL_POST_CONVOLUTION_RED_BIAS_SGIX = 0x80D7;
    public static final int GL_POST_CONVOLUTION_GREEN_BIAS_SGIX = 0x80D8;
    public static final int GL_POST_CONVOLUTION_BLUE_BIAS_SGIX = 0x80D9;
    public static final int GL_POST_CONVOLUTION_ALPHA_BIAS_SGIX = 0x80DA;
    public static final int GL_POST_TEXTURE_FILTER_BIAS_SGIX = 0x80CB;
    public static final int GL_POST_TEXTURE_FILTER_SCALE_SGIX = 0x80CC;
    public static final int GL_POST_TEXTURE_FILTER_BIAS_RANGE_SGIX = 0x818A;
    public static final int GL_POST_TEXTURE_FILTER_SCALE_RANGE_SGIX = 0x8189;
    public static final int GL_POST_CONVOLUTION_FILTER_SGIX = 0x80E4;
    public static final int GL_POST_COLOR_MATRIX_FILTER_SGIX = 0x80E5;
    public static final int GL_COLOR_TABLE_FORMAT_SGI = 0x80D8;
    public static final int GL_COLOR_TABLE_WIDTH_SGI = 0x80D9;
    public static final int GL_COLOR_TABLE_RED_SIZE_SGI = 0x80DA;
    public static final int GL_COLOR_TABLE_GREEN_SIZE_SGI = 0x80DB;
    public static final int GL_COLOR_TABLE_BLUE_SIZE_SGI = 0x80DC;
    public static final int GL_COLOR_TABLE_ALPHA_SIZE_SGI = 0x80DD;
    public static final int GL_COLOR_TABLE_LUMINANCE_SIZE_SGI = 0x80DE;
    public static final int GL_COLOR_TABLE_INTENSITY_SIZE_SGI = 0x80DF;
    public static final int GL_POST_CONVOLUTION_COLOR_TABLE_SGI = 0x80D1;
    public static final int GL_POST_COLOR_MATRIX_COLOR_TABLE_SGI = 0x80D2;
    public static final int GL_PROXY_COLOR_TABLE_SGI = 0x80D3;
    public static final int GL_PROXY_POST_COLOR_MATRIX_COLOR_TABLE_SGI = 0x80D5;
    public static final int GL_COLOR_TABLE_SGI_ = 0x80D0;
    public static final int GL_PROXY_TEXTURE_COLOR_TABLE_SGI = 0x80BD;
    public static final int GL_TEXTURE_COLOR_TABLE_SGI = 0x80BC;
    public static final int GL_CONSTANT_COLOR0_S3TC = 0x8C36;
    public static final int GL_CONSTANT_COLOR1_S3TC = 0x8C37;
    public static final int GL_CONSTANT_COLOR_SUNH = 0x81D4;
    public static final int GL_REND_screen_coordinates = 0x8490;
    public static final int GL_TEXTURE_1D_STACK_MESAX = 0x875A;
    public static final int GL_TEXTURE_2D_STACK_MESAX = 0x875B;
    public static final int GL_TEXTURE_3D_STACK_MESAX = 0x875C;
    public static final int GL_PROXY_TEXTURE_1D_STACK_MESAX = 0x875D;
    public static final int GL_PROXY_TEXTURE_2D_STACK_MESAX = 0x875E;
    public static final int GL_PROXY_TEXTURE_3D_STACK_MESAX = 0x875F;
    public static final int GL_TEXTURE_STACK_DEPTH_MESAX = 0x8760;
    public static final int GL_TEXTURE_1D_STACK_BINDING_MESAX = 0x8761;
    public static final int GL_TEXTURE_2D_STACK_BINDING_MESAX = 0x8762;
    public static final int GL_TEXTURE_3D_STACK_BINDING_MESAX = 0x8763;
    public static final int GL_ARRAY_BUFFER_SIZE = 0x8764;
    public static final int GL_ARRAY_BUFFER_USAGE = 0x8765;
    public static final int GL_FOG_COORD_ARRAY_LIST_STRIDE = 0x8090;
    public static final int GL_SECONDARY_COLOR_ARRAY_LIST_STRIDE = 0x8093;
    public static final int GL_CURRENT_SECONDARY_COLOR = 0x8459;
    public static final int GL_FOG_COORD_ARRAY = 0x8457;
    public static final int GL_FOG_COORD = 0x8454;
    public static final int GL_FOG_COORD_ARRAY_POINTER = 0x8456;
    public static final int GL_FOG_COORD_ARRAY_TYPE = 0x8455;
    public static final int GL_FOG_COORD_ARRAY_STRIDE = 0x8456;
    public static final int GL_SECONDARY_COLOR_ARRAY = 0x845E;
    public static final int GL_SECONDARY_COLOR_ARRAY_POINTER = 0x845D;
    public static final int GL_CURRENT_FOG_COORD = 0x8455;
    public static final int GL_FOG_COORDINATE_ARRAY = 0x8457;
    public static final int GL_FOG_COORDINATE = 0x8454;
    public static final int GL_FOG_COORDINATE_ARRAY_POINTER = 0x8456;
    public static final int GL_FOG_COORDINATE_ARRAY_TYPE = 0x8454;
    public static final int GL_FOG_COORDINATE_ARRAY_STRIDE = 0x8455;
    public static final int GL_FOG_COORD_ARRAY_SOURCE = 0x8450;
    public static final int GL_FOG_COORD_ARRAY_LIST_STRIDE_ = 0x8090;
    public static final int GL_FOG_COORD_ARRAY_POINTER_ = 0x8456;
    public static final int GL_CURRENT_FOG_COORD_ = 0x8455;
    public static final int GL_FOG_COORD_ARRAY_TYPE_ = 0x8454;
    public static final int GL_FOG_COORD_ARRAY_STRIDE_ = 0x8455;
    public static final int GL_LIGHT_MODEL_CONTROL_EXT = 0x81B8;
    public static final int GL_SPLIT_MASTER_ARRAY_EXT = 0x814D;
    public static final int GL_3D_COLOR_EXT = 0x8177;
    public static final int GL_4D_COLOR_EXT = 0x8178;
    public static final int GL_4D_COLOR_TEXTURE_EXT = 0x8179;
    public static final int GL_1PASS_EXT = 0x80A1;
    public static final int GL_2PASS_0_EXT = 0x80A2;
    public static final int GL_2PASS_1_EXT = 0x80A3;
    public static final int GL_4PASS_0_EXT = 0x80A4;
    public static final int GL_4PASS_1_EXT = 0x80A5;
    public static final int GL_4PASS_2_EXT = 0x80A6;
    public static final int GL_4PASS_3_EXT = 0x80A7;
    public static final int GL_PIXEL_TRANSFORM_2D_EXT = 0x8334;
    public static final int GL_PIXEL_MAG_FILTER_EXT = 0x8331;
    public static final int GL_PIXEL_MIN_FILTER_EXT = 0x8332;
    public static final int GL_PIXEL_CUBIC_WEIGHT_EXT = 0x8333;
    public static final int GL_CUBIC_EXT = 0x8330;
    public static final int GL_AVERAGE_EXT = 0x8335;
    public static final int GL_TRANSFORM_2D_EXT = 0x8340;
    public static final int GL_OBJECT_MODELVIEW_EXT = 0x8342;
    public static final int GL_OBJECT_PROJECTION_EXT = 0x8343;
    public static final int GL_OBJECT_PLANE_EXT = 0x8344;
    public static final int GL_EYE_PLANE_EXT = 0x8345;
    public static final int GL_FILTER4_SGIS = 0x8146;
    public static final int GL_PIXEL_MIN_FILTER_SGIS = 0x8332;
    public static final int GL_PIXEL_MAG_FILTER_SGIS = 0x8331;
    public static final int GL_PIXEL_CUBIC_WEIGHT_SGIS = 0x8333;
    public static final int GL_CUBIC_SGIS = 0x8330;
    public static final int GL_AVERAGE_SGIS = 0x8335;
    public static final int GL_FRAGMENT_LIGHT0_SGIX = 0x8350;
    public static final int GL_FRAGMENT_LIGHT1_SGIX = 0x8351;
    public static final int GL_FRAGMENT_LIGHT2_SGIX = 0x8352;
    public static final int GL_FRAGMENT_LIGHT3_SGIX = 0x8353;
    public static final int GL_FRAGMENT_LIGHT4_SGIX = 0x8354;
    public static final int GL_FRAGMENT_LIGHT5_SGIX = 0x8355;
    public static final int GL_FRAGMENT_LIGHT6_SGIX = 0x8356;
    public static final int GL_FRAGMENT_LIGHT7_SGIX = 0x8357;
    public static final int GL_FRAGMENT_LIGHT_MODEL_AMBIENT_SGIX = 0x834D;
    public static final int GL_FRAGMENT_LIGHT_MODEL_LOCAL_VIEWER_SGIX = 0x834E;
    public static final int GL_FRAGMENT_LIGHT_MODEL_NORMAL_INTERPOLATION_SGIX = 0x834F;
    public static final int GL_FRAGMENT_COLOR_MATERIAL_FACE_SGIX = 0x834A;
    public static final int GL_FRAGMENT_COLOR_MATERIAL_PARAMETER_SGIX = 0x834B;
    public static final int GL_PIXEL_TRANSFORM_2D_MATRIX_SGIX = 0x8338;
    public static final int GL_PIXEL_TRANSFORM_2D_STACK_DEPTH_SGIX = 0x8336;
    public static final int GL_PIXEL_TRANSFORM_2D_IMAGE_STACK_DEPTH_SGIX = 0x8336;
    public static final int GL_PIXEL_TRANSFORM_2D_IMAGE_SGIX = 0x8335;
    public static final int GL_PIXEL_TRANSFORM_2D_CONTENT_SGIX = 0x8338;
    public static final int GL_PIXEL_TRANSFORM_2D_MODEL_SGIX = 0x8337;
    public static final int GL_PIXEL_TRANSFORM_2D_STACK_DEPTH_EXT = 0x8336;
    public static final int GL_PIXEL_TRANSFORM_2D_MATRIX_EXT = 0x8338;
    public static final int GL_PIXEL_TRANSFORM_2D_EXT_ = 0x8334;
    public static final int GL_PIXEL_MAG_FILTER_EXT_ = 0x8331;
    public static final int GL_PIXEL_MIN_FILTER_EXT_ = 0x8332;
    public static final int GL_PIXEL_CUBIC_WEIGHT_EXT_ = 0x8333;
    public static final int GL_CUBIC_EXT_ = 0x8330;
    public static final int GL_AVERAGE_EXT_ = 0x8335;
    public static final int GL_TRANSFORM_2D_EXT_ = 0x8340;
    public static final int GL_OBJECT_MODELVIEW_EXT_ = 0x8342;
    public static final int GL_OBJECT_PROJECTION_EXT_ = 0x8343;
    public static final int GL_OBJECT_PLANE_EXT_ = 0x8344;
    public static final int GL_EYE_PLANE_EXT_ = 0x8345;
    public static final int GL_FILTER4_SGIS_ = 0x8146;
    public static final int GL_PIXEL_MIN_FILTER_SGIS_ = 0x8332;
    public static final int GL_PIXEL_MAG_FILTER_SGIS_ = 0x8331;
    public static final int GL_PIXEL_CUBIC_WEIGHT_SGIS_ = 0x8333;
    public static final int GL_CUBIC_SGIS_ = 0x8330;
    public static final int GL_AVERAGE_SGIS_ = 0x8335;
    public static final int GL_FRAGMENT_LIGHT0_SGIX_ = 0x8350;
    public static final int GL_FRAGMENT_LIGHT1_SGIX_ = 0x8351;
    public static final int GL_FRAGMENT_LIGHT2_SGIX_ = 0x8352;
    public static final int GL_FRAGMENT_LIGHT3_SGIX_ = 0x8353;
    public static final int GL_FRAGMENT_LIGHT4_SGIX_ = 0x8354;
    public static final int GL_FRAGMENT_LIGHT5_SGIX_ = 0x8355;
    public static final int GL_FRAGMENT_LIGHT6_SGIX_ = 0x8356;
    public static final int GL_FRAGMENT_LIGHT7_SGIX_ = 0x8357;
    public static final int GL_FRAGMENT_LIGHT_MODEL_AMBIENT_SGIX_ = 0x834D;
    public static final int GL_FRAGMENT_LIGHT_MODEL_LOCAL_VIEWER_SGIX_ = 0x834E;
    public static final int GL_FRAGMENT_LIGHT_MODEL_NORMAL_INTERPOLATION_SGIX_ = 0x834F;
    public static final int GL_FRAGMENT_COLOR_MATERIAL_FACE_SGIX_ = 0x834A;
    public static final int GL_FRAGMENT_COLOR_MATERIAL_PARAMETER_SGIX_ = 0x834B;
    public static final int GL_PIXEL_TRANSFORM_2D_MATRIX_SGIX_ = 0x8338;
    public static final int GL_PIXEL_TRANSFORM_2D_STACK_DEPTH_SGIX_ = 0x8336;
    public static final int GL_PIXEL_TRANSFORM_2D_IMAGE_STACK_DEPTH_SGIX_ = 0x8336;
    public static final int GL_PIXEL_TRANSFORM_2D_IMAGE_SGIX_ = 0x8335;
    public static final int GL_PIXEL_TRANSFORM_2D_CONTENT_SGIX_ = 0x8338;
    public static final int GL_PIXEL_TRANSFORM_2D_MODEL_SGIX_ = 0x8337;
    public static final int GL_PIXEL_TRANSFORM_2D_STACK_DEPTH_EXT_ = 0x8336;
    public static final int GL_PIXEL_TRANSFORM_2D_MATRIX_EXT_ = 0x8338;

    public static int glGetError() { return 0; }
    public static void glEnable(int cap) {}
    public static void glDisable(int cap) {}
    public static boolean glIsEnabled(int cap) { return false; }
    public static void glGetBooleanv(int pname, ByteBuffer params) {}
    public static void glGetDoublev(int pname, ByteBuffer params) {}
    public static void glGetFloatv(int pname, FloatBuffer params) {}
    public static void glGetIntegerv(int pname, IntBuffer params) {}
    public static String glGetString(int name) { return null; }
    public static void glGetInteger(int pname, IntBuffer params) {}
    public static void glClear(int mask) {}
    public static void glClearColor(float red, float green, float blue, float alpha) {}
    public static void glClearDepth(double depth) {}
    public static void glClearDepthf(float depth) {}
    public static void glClearStencil(int s) {}
    public static void glFlush() {}
    public static void glFinish() {}
    public static void glBlendFunc(int sfactor, int dfactor) {}
    public static void glDepthFunc(int func) {}
    public static void glDepthMask(boolean flag) {}
    public static void glColorMask(boolean red, boolean green, boolean blue, boolean alpha) {}
    public static void glCullFace(int mode) {}
    public static void glFrontFace(int mode) {}
    public static void glLineWidth(float width) {}
    public static void glPolygonMode(int face, int mode) {}
    public static void glPolygonOffset(float factor, float units) {}
    public static void glScissor(int x, int y, int width, int height) {}
    public static void glViewport(int x, int y, int width, int height) {}
    public static void glPixelStorei(int pname, int param) {}
    public static void glPixelStoref(int pname, float param) {}
    public static void glReadBuffer(int src) {}
    public static void glDrawBuffer(int buf) {}
    public static void glStencilFunc(int func, int ref, int mask) {}
    public static void glStencilOp(int sfail, int dpfail, int dppass) {}
    public static void glStencilMask(int mask) {}
    public static void glHint(int target, int mode) {}
    public static void glDrawArrays(int mode, int first, int count) {}
    public static void glDrawElements(int mode, int count, int type, ByteBuffer indices) {}
    public static void glDrawElements(int mode, int count, int type, long indices) {}
    public static int glGenTextures() { return 0; }
    public static void glDeleteTextures(int texture) {}
    public static void glDeleteTextures(int[] textures) {}
    public static boolean glIsTexture(int texture) { return false; }
    public static void glBindTexture(int target, int texture) {}
    public static void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, ByteBuffer pixels) {}
    public static void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, long pixels) {}
    public static void glTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, ByteBuffer pixels) {}
    public static void glCopyTexImage2D(int target, int level, int internalformat, int x, int y, int width, int height, int border) {}
    public static void glCopyTexSubImage2D(int target, int level, int xoffset, int yoffset, int x, int y, int width, int height) {}
    public static void glTexParameteri(int target, int pname, int param) {}
    public static void glTexParameterf(int target, int pname, float param) {}
    public static void glGetTexParameteriv(int target, int pname, IntBuffer params) {}
    public static void glGetTexParameterfv(int target, int pname, FloatBuffer params) {}
    public static void glGetTexLevelParameteriv(int target, int level, int pname, IntBuffer params) {}
    public static void glGetTexLevelParameterfv(int target, int level, int pname, FloatBuffer params) {}
    public static void glReadPixels(int x, int y, int width, int height, int format, int type, ByteBuffer pixels) {}
    public static void glEnableClientState(int array) {}
    public static void glDisableClientState(int array) {}
    public static void glVertexPointer(int size, int type, int stride, ByteBuffer pointer) {}
    public static void glVertexPointer(int size, int type, int stride, long pointer) {}
    public static void glColorPointer(int size, int type, int stride, ByteBuffer pointer) {}
    public static void glTexCoordPointer(int size, int type, int stride, ByteBuffer pointer) {}
    public static void glNormalPointer(int type, int stride, ByteBuffer pointer) {}
    public static void glLoadMatrixf(FloatBuffer m) {}
    public static void glMatrixMode(int mode) {}
    public static void glPushMatrix() {}
    public static void glPopMatrix() {}
    public static void glLoadIdentity() {}
    public static void glTranslated(double x, double y, double z) {}
    public static void glTranslatef(float x, float y, float z) {}
    public static void glRotated(double angle, double x, double y, double z) {}
    public static void glRotatef(float angle, float x, float y, float z) {}
    public static void glScaled(double x, double y, double z) {}
    public static void glScalef(float x, float y, float z) {}
    public static void glOrtho(double left, double right, double bottom, double top, double znear, double zfar) {}
    public static void glFrustum(double left, double right, double bottom, double top, double znear, double zfar) {}
    public static void glAlphaFunc(int func, float ref) {}
    public static void glDepthRange(double zNear, double zFar) {}
    public static void glDepthRangef(float zNear, float zFar) {}
    public static void glPushAttrib(int mask) {}
    public static void glPopAttrib() {}
    public static void glPushClientAttrib(int mask) {}
    public static void glPopClientAttrib() {}
    public static void glIndexMask(int mask) {}
    public static void glEdgeFlag(boolean flag) {}
    public static void glVertex2f(float x, float y) {}
    public static void glVertex3f(float x, float y, float z) {}
    public static void glNormal3f(float nx, float ny, float nz) {}
    public static void glTexCoord2f(float s, float t) {}
    public static void glColor3f(float red, float green, float blue) {}
    public static void glColor4f(float red, float green, float blue, float alpha) {}
    public static void glRasterPos2i(int x, int y) {}
    public static void glDrawPixels(int width, int height, int format, int type, ByteBuffer pixels) {}
    public static void glPixelZoom(float xfactor, float yfactor) {}
    public static void glPixelTransferf(int pname, float param) {}
    public static void glPixelTransferi(int pname, int param) {}
    public static void glPrioritizeTextures(int[] textures, FloatBuffer priorities) {}
    public static void glGetPointerv(int pname, ByteBuffer params) {}
    public static void glGetClipPlane(double[] equation) {}
    public static void glClipPlane(int plane, DoubleBuffer equation) {}
    public static void glGetLightfv(int light, int pname, FloatBuffer params) {}
    public static void glGetMaterialfv(int face, int pname, FloatBuffer params) {}
    public static void glGetTexEnvfv(int target, int pname, FloatBuffer params) {}
    public static void glGetTexEnviv(int target, int pname, IntBuffer params) {}
    public static void glGetTexGendv(int coord, int pname, DoubleBuffer params) {}
    public static void glGetTexGenfv(int coord, int pname, FloatBuffer params) {}
    public static void glGetTexGeniv(int coord, int pname, IntBuffer params) {}
    public static void glGetTexImage(int target, int level, int format, int type, ByteBuffer pixels) {}
    public static void glShadeModel(int mode) {}
    public static void glLightf(int light, int pname, float param) {}
    public static void glLightModelf(int pname, float param) {}
    public static void glMaterialf(int face, int pname, float param) {}
    public static void glColorMaterial(int face, int mode) {}
    public static void glFogf(int pname, float param) {}
    public static void glFogi(int pname, int param) {}
    public static void glAccum(int op, float value) {}
    public static void glClearAccum(float red, float green, float blue, float alpha) {}
    public static void glClearIndex(float c) {}
    public static void glIndexd(double c) {}
    public static void glIndexf(float c) {}
    public static void glIndexi(int c) {}
    public static void glIndexub(byte c) {}
    public static void glIndexPointer(int type, int stride, ByteBuffer pointer) {}
    public static void glEdgeFlagPointer(int stride, ByteBuffer pointer) {}
    public static void glArrayElement(int i) {}
    public static void glBegin(int mode) {}
    public static void glEnd() {}
    public static void glRectf(float x1, float y1, float x2, float y2) {}
    public static void glRecti(int x1, int y1, int x2, int y2) {}
    public static void glEvalCoord1f(float u) {}
    public static void glEvalCoord2f(float u, float v) {}
    public static void glInitNames() {}
    public static void glLoadName(int name) {}
    public static void glPassThrough(float token) {}
    public static void glRenderMode(int mode) {}
    public static void glSelectBuffer(int size, IntBuffer buffer) {}
    public static void glFeedbackBuffer(int size, int type, FloatBuffer buffer) {}
    public static void glNewList(int list, int mode) {}
    public static void glEndList() {}
    public static void glCallList(int list) {}
    public static void glCallLists(int n, int type, ByteBuffer lists) {}
    public static int glGenLists(int range) { return 0; }
    public static void glDeleteLists(int list, int range) {}
    public static boolean glIsList(int list) { return false; }
    public static void glListBase(int base) {}
    public static int glGetInteger(int pname) { return 0; }
}
