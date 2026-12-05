package net.minecraft.resource;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import java.util.Optional;

public record ResourcePackInfo(String id, Text title, ResourcePackSource source, Optional<VersionedIdentifier> knownPackInfo) {
	public Text getInformationText(boolean enabled, Text description) { throw new UnsupportedOperationException(); }
}
