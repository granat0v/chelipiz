package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Uuids;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HoverEvent {
	public static final Codec<HoverEvent> CODEC = null;
	Action getAction();
	enum Action implements StringIdentifiable {
		SHOW_TEXT, SHOW_ITEM, SHOW_ENTITY;
		Action() {}
		public static Codec<Action> UNVALIDATED_CODEC;
		public static Codec<Action> CODEC;
		private String name;
		private boolean parsable;
		public MapCodec<? extends HoverEvent> codec;
		Action(String name, boolean parsable, MapCodec<? extends HoverEvent> codec) { throw new UnsupportedOperationException(); }
		public boolean isParsable() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		private static DataResult<Action> validate(Action action) { throw new UnsupportedOperationException(); }
	}
	class EntityContent {
		public static MapCodec<EntityContent> CODEC;
		public EntityType<?> entityType;
		public UUID uuid;
		public Optional<Text> name;
		private List<Text> tooltip;
		public EntityContent(EntityType<?> entityType, UUID uuid, Text name) { throw new UnsupportedOperationException(); }
		public EntityContent(EntityType<?> entityType, UUID uuid, Optional<Text> name) { throw new UnsupportedOperationException(); }
		public List<Text> asTooltip() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public EntityContent() {}
	}
	record ShowEntity(EntityContent entity) implements HoverEvent {
		public static MapCodec<ShowEntity> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record ShowItem(ItemStack item) implements HoverEvent {
		public static MapCodec<ShowItem> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
	}
	record ShowText(Text value) implements HoverEvent {
		public static MapCodec<ShowText> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
}
