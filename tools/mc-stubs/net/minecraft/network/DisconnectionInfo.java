package net.minecraft.network;

import net.minecraft.text.Text;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;

public record DisconnectionInfo(Text reason, Optional<Path> report, Optional<URI> bugReportLink) {
}
