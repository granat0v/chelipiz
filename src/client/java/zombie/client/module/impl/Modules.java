package zombie.client.module.impl;

import zombie.client.module.Module;
import zombie.client.module.impl.combat.AimAssist;
import zombie.client.module.impl.combat.AutoAnchor;
import zombie.client.module.impl.combat.AutoClicker;
import zombie.client.module.impl.combat.AutoCrystal;
import zombie.client.module.impl.combat.ClickPearl;
import zombie.client.module.impl.combat.ElytraSwap;
import zombie.client.module.impl.combat.ElytraTarget;
import zombie.client.module.impl.combat.Phase;
import zombie.client.module.impl.combat.FakePlayer;
import zombie.client.module.impl.combat.Reach;
import zombie.client.module.impl.combat.Surround;
import zombie.client.module.impl.combat.TriggerBot;
import zombie.client.module.impl.render.AspectRatio;
import zombie.client.module.impl.render.BetterMinecraft;
import zombie.client.module.impl.render.Chams;
import zombie.client.module.impl.render.CustomHand;
import zombie.client.module.impl.render.FreeLook;
import zombie.client.module.impl.render.FuckTrash;
import zombie.client.module.impl.render.FullBright;
import zombie.client.module.impl.render.HandChams;
import zombie.client.module.impl.render.ItemPhysic;
import zombie.client.module.impl.render.MotionBlur;
import zombie.client.module.impl.render.SwingAnimation;
import zombie.client.module.impl.render.Zoom;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.module.impl.visual.ArrowTrails;
import zombie.client.module.impl.visual.BlockEsp;
import zombie.client.module.impl.visual.BlockOutline;
import zombie.client.module.impl.visual.Drops;
import zombie.client.module.impl.visual.Glint;
import zombie.client.module.impl.visual.Breadcrumbs;
import zombie.client.module.impl.visual.Crosshair;
import zombie.client.module.impl.visual.DamageNumbers;
import zombie.client.module.impl.visual.Tags;
import zombie.client.module.impl.visual.Esp;
import zombie.client.module.impl.visual.Halo;
import zombie.client.module.impl.visual.HoleEsp;
import zombie.client.module.impl.visual.JumpCircles;
import zombie.client.module.impl.visual.KillEffect;
import zombie.client.module.impl.visual.NameProtect;
import zombie.client.module.impl.visual.TargetEsp;
import zombie.client.module.impl.visual.TnTTimer;
import zombie.client.module.impl.visual.TotemPopChams;
import zombie.client.module.impl.visual.Trails;
import zombie.client.module.impl.visual.Trajectories;

import java.util.List;

/** Module registry, in the order the cards appear. */
public final class Modules {
    private Modules() {
    }

    public static List<Module> create() {
        return List.of(
                new AttackAura(), new AntiBot(), new Velocity(), new Criticals(), new AutoTotem(), new FakePlayer(),
                new TriggerBot(), new AutoClicker(), new AimAssist(), new Reach(),
                new AutoCrystal(), new AutoAnchor(), new Surround(),
                new ClickPearl(), new Phase(), new ElytraTarget(), new ElytraSwap(),
                new Sprint(), new Speed(), new NoSlow(), new WTap(), new NoRotate(),
                // visuals: combat marks first, then world effects, then camera and screen tweaks
                new TargetEsp(), new Breadcrumbs(), new Esp(), new Chams(), new HandChams(), new SwingAnimation(), new CustomHand(), new Crosshair(), new DamageNumbers(), new Tags(),
                new KillEffect(), new TotemPopChams(), new Trajectories(), new ArrowTrails(), new Drops(),
                new Trails(), new JumpCircles(), new Halo(), new BlockOutline(), new BlockEsp(), new HoleEsp(), new TnTTimer(),
                new Ambience(), new Glint(), new FullBright(), new MotionBlur(), new AspectRatio(),
                new BetterMinecraft(),
                new Zoom(), new FreeLook(), new ItemPhysic(), new FuckTrash(), new NameProtect(),
                new AutoTool(), new FastPlace(), new NoFall(), new AutoArmor(), new AutoEat(), new ChestStealer(), new Refill(),
                new Timer(), new Weather(), new Friends(), new Replay(), new Optimazer(), new Sounds(), new Commands(),
                new AntiAFK(), new PvpStats(),
                new ClickGuiModule(), new HudModule(), new InterfaceModule());
    }
}
