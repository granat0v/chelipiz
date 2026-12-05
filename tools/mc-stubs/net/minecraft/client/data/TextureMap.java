package net.minecraft.client.data;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public class TextureMap {
	private Map<TextureKey, Identifier> entries;
	private Set<TextureKey> inherited;
	public TextureMap put(TextureKey key, Identifier id) { throw new UnsupportedOperationException(); }
	public TextureMap register(TextureKey key, Identifier id) { throw new UnsupportedOperationException(); }
	public Stream<TextureKey> getInherited() { throw new UnsupportedOperationException(); }
	public TextureMap copy(TextureKey parent, TextureKey child) { throw new UnsupportedOperationException(); }
	public TextureMap inherit(TextureKey parent, TextureKey child) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(TextureKey key) { throw new UnsupportedOperationException(); }
	public TextureMap copyAndAdd(TextureKey key, Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap all(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap texture(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap texture(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap all(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap cross(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap side(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap crossAndCrossEmissive(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap cross(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap plant(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap plantAndCrossEmissive(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap plant(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap rail(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap rail(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap wool(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap flowerbed(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap wool(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap stem(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap stemAndUpper(Block stem, Block upper) { throw new UnsupportedOperationException(); }
	public static TextureMap pattern(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap fan(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap crop(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap paneAndTopForEdge(Block block, Block top) { throw new UnsupportedOperationException(); }
	public static TextureMap of(TextureKey key, Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap sideEnd(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideAndTop(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap pottedAzaleaBush(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideAndEndForTop(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideEnd(Identifier side, Identifier end) { throw new UnsupportedOperationException(); }
	public static TextureMap textureSideTop(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap textureParticle(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideTopBottom(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap wallSideTopBottom(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap wallSideEnd(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap topBottom(Identifier top, Identifier bottom) { throw new UnsupportedOperationException(); }
	public static TextureMap topBottom(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap particle(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap particle(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap fire0(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap fire1(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap lantern(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap torch(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap torch(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap trialSpawner(Block block, String side, String top) { throw new UnsupportedOperationException(); }
	public static TextureMap vault(Block block, String front, String side, String top, String bottom) { throw new UnsupportedOperationException(); }
	public static TextureMap particle(Item item) { throw new UnsupportedOperationException(); }
	public static TextureMap sideFrontBack(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideFrontTopBottom(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideFrontTop(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap sideFrontEnd(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap top(Block top) { throw new UnsupportedOperationException(); }
	public static TextureMap frontSideWithCustomBottom(Block block, Block bottom) { throw new UnsupportedOperationException(); }
	public static TextureMap frontTopSide(Block frontTopSideBlock, Block downBlock) { throw new UnsupportedOperationException(); }
	public static TextureMap snifferEgg(String age) { throw new UnsupportedOperationException(); }
	public static TextureMap driedGhast(String hydration) { throw new UnsupportedOperationException(); }
	public static TextureMap campfire(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap candleCake(Block block, boolean lit) { throw new UnsupportedOperationException(); }
	public static TextureMap cauldron(Identifier content) { throw new UnsupportedOperationException(); }
	public static TextureMap sculkShrieker(boolean canSummon) { throw new UnsupportedOperationException(); }
	public static TextureMap bars(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap layer0(Item item) { throw new UnsupportedOperationException(); }
	public static TextureMap layer0(Block block) { throw new UnsupportedOperationException(); }
	public static TextureMap layer0(Identifier id) { throw new UnsupportedOperationException(); }
	public static TextureMap layered(Identifier layer0, Identifier layer1) { throw new UnsupportedOperationException(); }
	public static TextureMap layered(Identifier layer0, Identifier layer1, Identifier layer2) { throw new UnsupportedOperationException(); }
	public static Identifier getId(Block block) { throw new UnsupportedOperationException(); }
	public static Identifier getSubId(Block block, String suffix) { throw new UnsupportedOperationException(); }
	public static Identifier getId(Item item) { throw new UnsupportedOperationException(); }
	public static Identifier getSubId(Item item, String suffix) { throw new UnsupportedOperationException(); }
}
