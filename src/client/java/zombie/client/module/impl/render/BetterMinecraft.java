package zombie.client.module.impl.render;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.gl.ShaderProgram;

/**
 * BetterMinecraft, written for this client: the things the vanilla game leaves abrupt or tiring, done smoothly.
 * <ul>
 *   <li><b>Smooth F5</b> - the third-person camera eases into and out of its angles instead of snapping, so
 *   switching to the back view and looking around is a fluid turn rather than a jump.</li>
 *   <li><b>Smooth player motion</b> - in F5 the camera trails the player a touch, so fast movement reads as a
 *   flowing glide instead of a stutter.</li>
 *   <li><b>Screen post</b> - saturation, contrast and a gentle sharpen over the whole frame, so the world keeps
 *   its punch without the harshness of a blunt filter.</li>
 *   <li><b>Smooth screens</b> - menus and screens glide in and out on a short ease instead of popping.</li>
 *   <li><b>See through in F5</b> - blocks between the camera and the player become faint, so the view never
 *   blocks behind a wall.</li>
 * </ul>
 * Everything has its own switch and amount, and the whole thing stays off until you ask for it.
 */
public final class BetterMinecraft extends Module {
    private static BetterMinecraft instance;

    private static final ShaderProgram[] POST = new ShaderProgram[1];

    private final BoolSetting smoothF5 = add(new BoolSetting("Smooth F5", true)
            .describe("Ease the third-person camera into its angles instead of snapping to them"));
    private final NumberSetting f5Ease = add(new NumberSetting("F5 ease", 7, 1, 24, 1).suffix("x")
            .visibleWhen(() -> smoothF5.get())
            .describe("How quickly the camera catches up with the view: low is a slow, cinematic turn"));
    private final BoolSetting smoothMotion = add(new BoolSetting("Smooth player motion", true)
            .describe("In F5 the camera trails the player a little, so movement glides instead of jumping"));
    private final NumberSetting motionEase = add(new NumberSetting("Motion trail", 5, 1, 20, 1).suffix("x")
            .visibleWhen(() -> smoothMotion.get())
            .describe("How far behind the player the camera lags while it catches up"));
    private final BoolSetting xrayF5 = add(new BoolSetting("See through in F5", false)
            .describe("Blocks between the camera and the player turn faint in third-person view"));
    private final NumberSetting xrayDistance = add(new NumberSetting("X-ray range", 12, 2, 40, 1).suffix("блоков")
            .visibleWhen(() -> xrayF5.get())
            .describe("How far away blocks are still drawn faintly"));
    private final BoolSetting smoothScreens = add(new BoolSetting("Smooth screens", true)
            .describe("Menus and screens glide in and out on a short ease instead of popping"));

    private final NumberSetting saturationAmount = add(new NumberSetting("Saturation", 100, 0, 200, 5).suffix("%")
            .describe("100% is unchanged, below 100% is muted, above 100% is punchier"));
    private final NumberSetting contrastAmount = add(new NumberSetting("Contrast", 100, 50, 180, 5).suffix("%")
            .describe("100% is unchanged"));
    private final NumberSetting sharpenAmount = add(new NumberSetting("Sharpen", 0, 0, 100, 5).suffix("%")
            .describe("0% is off; higher values add a light unsharp mask"));

    public BetterMinecraft() {
        super("BetterMinecraft", "Smooth F5, smooth motion, screen colour and seeing through in F5",
                Category.VISUALS);
        instance = this;
    }

    public static BetterMinecraft get() {
        if (instance == null) {
            instance = ModuleManager.get(BetterMinecraft.class);
        }
        return instance;
    }

    public static BetterMinecraft active() {
        BetterMinecraft self = get();
        return self != null && self.isEnabled() ? self : null;
    }

    public static ShaderProgram program() {
        ShaderProgram p = POST[0];
        if (p == null) {
            p = ShaderProgram.fromResources("zombie:screen_post",
                    "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/screen_post.fsh");
            POST[0] = p;
        }
        return p;
    }

    // ------------------------------------------------------------------ post

    public boolean postActive() {
        return Math.abs(saturationAmount.getFloat() - 100f) > 0.5f
                || Math.abs(contrastAmount.getFloat() - 100f) > 0.5f
                || sharpenAmount.getFloat() > 0.5f;
    }

    public float saturation() {
        return saturationAmount.getFloat() / 100f;
    }

    public float contrast() {
        return (contrastAmount.getFloat() - 100f) / 100f;
    }

    public float sharpen() {
        return sharpenAmount.getFloat() / 100f;
    }

    // ------------------------------------------------------------------ camera

    public boolean smoothCamera() {
        return smoothF5.get() && mc.world != null && !mc.options.getPerspective().isFirstPerson();
    }

    public float f5Ease() {
        return f5Ease.getFloat();
    }

    public boolean smoothPosition() {
        return smoothMotion.get() && mc.world != null && !mc.options.getPerspective().isFirstPerson();
    }

    public float motionEase() {
        return motionEase.getFloat();
    }

    public boolean xrayInF5() {
        return xrayF5.get() && mc.world != null && !mc.options.getPerspective().isFirstPerson();
    }

    public float xrayRange() {
        return xrayDistance.getFloat();
    }

    public boolean smoothScreens() {
        return smoothScreens.get();
    }

    /** True while any screen transition is being eased (the mixin uses it to pick the animation). */
    public static boolean easingScreens() {
        BetterMinecraft bm = active();
        return bm != null && bm.smoothScreens();
    }

    @Override
    public String getSuffix() {
        BetterMinecraft self = get();
        if (self == null) {
            return "";
        }
        return self.xrayInF5() ? "X-ray" : "";
    }
}
