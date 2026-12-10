package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.impl.combat.FakePlayer;
import aquamarine.aquamarine2.client.module.impl.render.AspectRatio;
import aquamarine.aquamarine2.client.module.impl.render.BetterMinecraft;
import aquamarine.aquamarine2.client.module.impl.render.Chams;
import aquamarine.aquamarine2.client.module.impl.render.FreeLook;
import aquamarine.aquamarine2.client.module.impl.render.FuckTrash;
import aquamarine.aquamarine2.client.module.impl.render.FullBright;
import aquamarine.aquamarine2.client.module.impl.render.HandChams;
import aquamarine.aquamarine2.client.module.impl.render.ItemPhysic;
import aquamarine.aquamarine2.client.module.impl.render.MotionBlur;
import aquamarine.aquamarine2.client.module.impl.render.WetGround;
import aquamarine.aquamarine2.client.module.impl.render.Zoom;
import aquamarine.aquamarine2.client.module.impl.visual.ArrowTrails;
import aquamarine.aquamarine2.client.module.impl.visual.AtmosphericTint;
import aquamarine.aquamarine2.client.module.impl.visual.BlockTracer;
import aquamarine.aquamarine2.client.module.impl.visual.ChunkGrid;
import aquamarine.aquamarine2.client.module.impl.visual.EntityGlow;
import aquamarine.aquamarine2.client.module.impl.visual.ItemGlow;
import aquamarine.aquamarine2.client.module.impl.visual.MobAura;
import aquamarine.aquamarine2.client.module.impl.visual.ReachIndicator;
import aquamarine.aquamarine2.client.module.impl.visual.SkyTint;
import aquamarine.aquamarine2.client.module.impl.visual.BlockOutline;
import aquamarine.aquamarine2.client.module.impl.visual.Drops;
import aquamarine.aquamarine2.client.module.impl.visual.Glint;
import aquamarine.aquamarine2.client.module.impl.visual.NightSky;
import aquamarine.aquamarine2.client.module.impl.visual.Breadcrumbs;
import aquamarine.aquamarine2.client.module.impl.visual.Crosshair;
import aquamarine.aquamarine2.client.module.impl.visual.CustomFog;
import aquamarine.aquamarine2.client.module.impl.visual.DamageNumbers;
import aquamarine.aquamarine2.client.module.impl.visual.Tags;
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
                new AttackAura(), new Velocity(), new Criticals(), new AutoTotem(), new FakePlayer(),
                new Sprint(), new Speed(), new NoSlow(),
                // visuals: combat marks first, then world effects, then camera and screen tweaks
                new TargetEsp(), new Breadcrumbs(), new Esp(), new Chams(), new HandChams(), new Crosshair(), new DamageNumbers(), new Tags(),
                new KillEffect(), new TotemPopChams(), new Trajectories(), new ArrowTrails(), new Drops(),
                new Particles(), new Trails(), new JumpCircles(), new Halo(), new BlockOutline(),
                new BlockTracer(), new ReachIndicator(), new ChunkGrid(), new EntityGlow(), new ItemGlow(), new MobAura(),
                new AtmosphericTint(), new SkyTint(),
                new CustomFog(), new NightSky(), new Glint(), new FullBright(), new WetGround(), new MotionBlur(), new AspectRatio(),
                new BetterMinecraft(),
                new Zoom(), new FreeLook(), new ItemPhysic(), new FuckTrash(),
                new AutoTool(), new FastPlace(), new NoFall(),
                new Timer(), new Weather(), new Friends(), new Replay(), new Sounds(), new MainMenu(), new Commands(),
                new ClickGuiModule(), new HudModule(), new InterfaceModule());
    }
}
