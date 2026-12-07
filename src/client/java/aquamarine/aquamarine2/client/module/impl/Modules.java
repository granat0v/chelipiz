package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.impl.combat.FakePlayer;
import aquamarine.aquamarine2.client.module.impl.render.AspectRatio;
import aquamarine.aquamarine2.client.module.impl.render.Chams;
import aquamarine.aquamarine2.client.module.impl.render.FreeLook;
import aquamarine.aquamarine2.client.module.impl.render.FuckTrash;
import aquamarine.aquamarine2.client.module.impl.render.FullBright;
import aquamarine.aquamarine2.client.module.impl.render.HandChams;
import aquamarine.aquamarine2.client.module.impl.render.ItemPhysic;
import aquamarine.aquamarine2.client.module.impl.render.MotionBlur;
import aquamarine.aquamarine2.client.module.impl.render.WetGround;
import aquamarine.aquamarine2.client.module.impl.render.Zoom;
import aquamarine.aquamarine2.client.module.impl.visual.BlockOutline;
import aquamarine.aquamarine2.client.module.impl.visual.Crosshair;
import aquamarine.aquamarine2.client.module.impl.visual.CustomFog;
import aquamarine.aquamarine2.client.module.impl.visual.DamageNumbers;
import aquamarine.aquamarine2.client.module.impl.visual.Esp;
import aquamarine.aquamarine2.client.module.impl.visual.Halo;
import aquamarine.aquamarine2.client.module.impl.visual.JumpCircles;
import aquamarine.aquamarine2.client.module.impl.visual.KillEffect;
import aquamarine.aquamarine2.client.module.impl.visual.Particles;
import aquamarine.aquamarine2.client.module.impl.visual.TargetEsp;
import aquamarine.aquamarine2.client.module.impl.visual.TotemPopChams;
import aquamarine.aquamarine2.client.module.impl.visual.Trails;
import aquamarine.aquamarine2.client.module.impl.visual.Trajectories;

import java.util.List;

/** Module registry, in the order the cards appear. */
public final class Modules {
    private Modules() {
    }

    public static List<Module> create() {
        return List.of(
                new KillAura(), new Velocity(), new Criticals(), new AutoTotem(),
                new FakePlayer(), new Crosshair(), new DamageNumbers(), new Esp(), new Trajectories(),
                new KillEffect(), new TargetEsp(), new TotemPopChams(),
                new Sprint(), new Speed(), new NoSlow(),
                new AspectRatio(), new Chams(), new FreeLook(), new FuckTrash(), new FullBright(), new HandChams(),
                new ItemPhysic(), new MotionBlur(), new WetGround(), new Zoom(),
                new BlockOutline(), new CustomFog(), new Halo(), new JumpCircles(), new Particles(), new Trails(),
                new AutoTool(), new FastPlace(), new NoFall(),
                new Timer(), new Weather(),
                new ClickGuiModule(), new HudModule(), new InterfaceModule());
    }
}
