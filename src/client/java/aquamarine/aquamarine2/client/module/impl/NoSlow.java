package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.TridentItem;
import net.minecraft.item.consume.UseAction;

import java.util.List;

/** Keeps walking speed while eating, blocking, drawing a bow or drinking. */
public final class NoSlow extends Module {
    private final MultiSetting items = add(new MultiSetting("Предметы", List.of("Еда", "Щит", "Лук", "Зелья"), "Еда", "Щит", "Лук", "Зелья"));

    public NoSlow() {
        super("NoSlow", "Не замедляет при еде, щите и луке", Category.MOVEMENT);
    }

    /** Whether the item the player is using right now should not slow them down. */
    public static boolean ignores(PlayerEntity player) {
        NoSlow module = ModuleManager.get(NoSlow.class);
        if (!module.isEnabled()) {
            return false;
        }
        ItemStack stack = player.getActiveItem();
        if (stack.getItem() instanceof ShieldItem) {
            return module.items.has("Щит");
        }
        if (stack.getItem() instanceof BowItem || stack.getItem() instanceof CrossbowItem || stack.getItem() instanceof TridentItem) {
            return module.items.has("Лук");
        }
        UseAction action = stack.getUseAction();
        if (action == UseAction.DRINK) {
            return module.items.has("Зелья");
        }
        if (action == UseAction.EAT || stack.contains(DataComponentTypes.FOOD)) {
            return module.items.has("Еда");
        }
        return false;
    }
}
