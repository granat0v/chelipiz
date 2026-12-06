package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;

import java.util.List;

/** Draws the vanilla glowing outline around chosen entities, visible through blocks. */
public final class Esp extends Module {
    private final MultiSetting targets = add(new MultiSetting("Подсвечивать", List.of("Игроки", "Мобы", "Животные", "Предметы"), "Игроки", "Мобы"));
    private final ColorSetting players = add(new ColorSetting("Игроки", 0xFF5FD7FF, false));
    private final ColorSetting mobs = add(new ColorSetting("Мобы", 0xFFFF6B5F, false));
    private final ColorSetting animals = add(new ColorSetting("Животные", 0xFF8BE07A, false));
    private final ColorSetting items = add(new ColorSetting("Предметы", 0xFFF2D06B, false));

    public Esp() {
        super("ESP", "Контур вокруг сущностей сквозь блоки", Category.VISUALS);
    }

    /** Outline color for the entity, or -1 when it is not highlighted. */
    public static int color(Entity entity) {
        Esp esp = ModuleManager.get(Esp.class);
        if (!esp.isEnabled() || entity == MinecraftClient.getInstance().player) {
            return -1;
        }
        if (entity instanceof PlayerEntity) {
            return esp.targets.has("Игроки") ? esp.players.argb() & 0xFFFFFF : -1;
        }
        if (entity instanceof ItemEntity) {
            return esp.targets.has("Предметы") ? esp.items.argb() & 0xFFFFFF : -1;
        }
        if (!(entity instanceof LivingEntity) || entity instanceof ArmorStandEntity) {
            return -1;
        }
        if (entity instanceof Monster) {
            return esp.targets.has("Мобы") ? esp.mobs.argb() & 0xFFFFFF : -1;
        }
        return esp.targets.has("Животные") ? esp.animals.argb() & 0xFFFFFF : -1;
    }
}
