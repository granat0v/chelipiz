package net.minecraft.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.AssetInfo;
import java.util.Optional;

public class AdvancementDisplay {
	private static int FLAG_HAS_BACKGROUND;
	private static int FLAG_SHOW_TOAST;
	private static int FLAG_HIDDEN;
	public static Codec<AdvancementDisplay> CODEC;
	public static PacketCodec<RegistryByteBuf, AdvancementDisplay> PACKET_CODEC;
	private Text title;
	private Text description;
	private ItemStack icon;
	private Optional<AssetInfo.TextureAssetInfo> background;
	private AdvancementFrame frame;
	private boolean showToast;
	private boolean announceToChat;
	private boolean hidden;
	private float x;
	private float y;
	public AdvancementDisplay(ItemStack icon, Text title, Text description, Optional<AssetInfo.TextureAssetInfo> background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) { throw new UnsupportedOperationException(); }
	public void setPos(float x, float y) { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public Text getDescription() { throw new UnsupportedOperationException(); }
	public ItemStack getIcon() { throw new UnsupportedOperationException(); }
	public Optional<AssetInfo.TextureAssetInfo> getBackground() { throw new UnsupportedOperationException(); }
	public AdvancementFrame getFrame() { throw new UnsupportedOperationException(); }
	public float getX() { throw new UnsupportedOperationException(); }
	public float getY() { throw new UnsupportedOperationException(); }
	public boolean shouldShowToast() { throw new UnsupportedOperationException(); }
	public boolean shouldAnnounceToChat() { throw new UnsupportedOperationException(); }
	public boolean isHidden() { throw new UnsupportedOperationException(); }
	private void toPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private static AdvancementDisplay fromPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public AdvancementDisplay() {}
}
