package net.minecraft.scoreboard;

import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.*;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Team extends AbstractTeam {
	private static int FRIENDLY_FIRE_FLAG;
	private static int SHOW_INVISIBLES_FLAG;
	private Scoreboard scoreboard;
	private String name;
	private Set<String> playerList;
	private Text displayName;
	private Text prefix;
	private Text suffix;
	private boolean friendlyFire;
	private boolean showFriendlyInvisibles;
	private VisibilityRule nameTagVisibilityRule;
	private VisibilityRule deathMessageVisibilityRule;
	private Formatting color;
	private CollisionRule collisionRule;
	private Style nameStyle;
	public Team(Scoreboard scoreboard, String name) { throw new UnsupportedOperationException(); }
	public Packed pack() { throw new UnsupportedOperationException(); }
	public Scoreboard getScoreboard() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public MutableText getFormattedName() { throw new UnsupportedOperationException(); }
	public void setDisplayName(Text displayName) { throw new UnsupportedOperationException(); }
	public void setPrefix(Text prefix) { throw new UnsupportedOperationException(); }
	public Text getPrefix() { throw new UnsupportedOperationException(); }
	public void setSuffix(Text suffix) { throw new UnsupportedOperationException(); }
	public Text getSuffix() { throw new UnsupportedOperationException(); }
	public Collection<String> getPlayerList() { throw new UnsupportedOperationException(); }
	public MutableText decorateName(Text name) { throw new UnsupportedOperationException(); }
	public static MutableText decorateName(AbstractTeam team, Text name) { throw new UnsupportedOperationException(); }
	public boolean isFriendlyFireAllowed() { throw new UnsupportedOperationException(); }
	public void setFriendlyFireAllowed(boolean friendlyFire) { throw new UnsupportedOperationException(); }
	public boolean shouldShowFriendlyInvisibles() { throw new UnsupportedOperationException(); }
	public void setShowFriendlyInvisibles(boolean showFriendlyInvisibles) { throw new UnsupportedOperationException(); }
	public VisibilityRule getNameTagVisibilityRule() { throw new UnsupportedOperationException(); }
	public VisibilityRule getDeathMessageVisibilityRule() { throw new UnsupportedOperationException(); }
	public void setNameTagVisibilityRule(VisibilityRule nameTagVisibilityRule) { throw new UnsupportedOperationException(); }
	public void setDeathMessageVisibilityRule(VisibilityRule deathMessageVisibilityRule) { throw new UnsupportedOperationException(); }
	public CollisionRule getCollisionRule() { throw new UnsupportedOperationException(); }
	public void setCollisionRule(CollisionRule collisionRule) { throw new UnsupportedOperationException(); }
	public int getFriendlyFlagsBitwise() { throw new UnsupportedOperationException(); }
	public void setFriendlyFlagsBitwise(int flags) { throw new UnsupportedOperationException(); }
	public void setColor(Formatting color) { throw new UnsupportedOperationException(); }
	public Formatting getColor() { throw new UnsupportedOperationException(); }
	public record Packed(String name, Optional<Text> displayName, Optional<Formatting> color, boolean allowFriendlyFire, boolean seeFriendlyInvisibles, Text memberNamePrefix, Text memberNameSuffix, VisibilityRule nameTagVisibility, VisibilityRule deathMessageVisibility, CollisionRule collisionRule, List<String> players) {
		public static Codec<Packed> CODEC;
	}
	public Team() {}
}
