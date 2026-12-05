package net.minecraft.block.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public interface Spawner {
	void setEntityType(EntityType<?> type, Random random);
	static void appendSpawnDataToTooltip(TypedEntityData<BlockEntityType<?>> nbtComponent, Consumer<Text> textConsumer, String spawnDataKey) { throw new UnsupportedOperationException(); }
	static Text getSpawnedEntityText(TypedEntityData<BlockEntityType<?>> nbtComponent, String spawnDataKey) { throw new UnsupportedOperationException(); }
}
