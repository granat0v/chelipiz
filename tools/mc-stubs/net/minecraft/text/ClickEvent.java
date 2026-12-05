package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;

public interface ClickEvent {
	public static final Codec<ClickEvent> CODEC = null;
	Action getAction();
	enum Action implements StringIdentifiable {
		OPEN_URL, OPEN_FILE, RUN_COMMAND, SUGGEST_COMMAND, SHOW_DIALOG, CHANGE_PAGE, COPY_TO_CLIPBOARD, CUSTOM;
		Action() {}
		public static Codec<Action> UNVALIDATED_CODEC;
		public static Codec<Action> CODEC;
		private String name;
		private boolean userDefinable;
		public MapCodec<? extends ClickEvent> codec;
		Action(String name, boolean userDefinable, MapCodec<? extends ClickEvent> codec) { throw new UnsupportedOperationException(); }
		public boolean isUserDefinable() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public MapCodec<? extends ClickEvent> getCodec() { throw new UnsupportedOperationException(); }
		public static DataResult<Action> validate(Action action) { throw new UnsupportedOperationException(); }
	}
	record ChangePage(int page) implements ClickEvent {
		public static MapCodec<ChangePage> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record CopyToClipboard(String value) implements ClickEvent {
		public static MapCodec<CopyToClipboard> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record Custom(Identifier id, Optional<NbtElement> payload) implements ClickEvent {
		public static MapCodec<Custom> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record OpenFile(String path) implements ClickEvent {
		public static MapCodec<OpenFile> CODEC;
		public File file() { throw new UnsupportedOperationException(); }
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record OpenUrl(URI uri) implements ClickEvent {
		public static MapCodec<OpenUrl> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record RunCommand(String command) implements ClickEvent {
		public static MapCodec<RunCommand> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record ShowDialog(RegistryEntry<Dialog> dialog) implements ClickEvent {
		public static MapCodec<ShowDialog> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
	record SuggestCommand(String command) implements ClickEvent {
		public static MapCodec<SuggestCommand> CODEC;
		public Action getAction() { throw new UnsupportedOperationException(); }
	}
}
