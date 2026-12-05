package net.minecraft.client.render.item.property.select;

import com.ibm.icu.text.DateFormat;
import com.ibm.icu.text.SimpleDateFormat;
import com.ibm.icu.util.Calendar;
import com.ibm.icu.util.TimeZone;
import com.ibm.icu.util.ULocale;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Date;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class LocalTimeProperty implements SelectProperty<String> {
	public static String DEFAULT_FORMATTED_TIME;
	private static long MILLIS_PER_SECOND;
	public static Codec<String> VALUE_CODEC;
	private static Codec<TimeZone> TIME_ZONE_CODEC;
	private static MapCodec<LocalTimeProperty.Data> DATA_CODEC;
	public static SelectProperty.Type<LocalTimeProperty, String> TYPE;
	private LocalTimeProperty.Data data;
	private DateFormat dateFormat;
	private long nextUpdateTime;
	private String currentTimeFormatted;
	public LocalTimeProperty(LocalTimeProperty.Data data, DateFormat dateFormat) { throw new UnsupportedOperationException(); }
	public static LocalTimeProperty create(String pattern, String locale, Optional<TimeZone> timeZone) { throw new UnsupportedOperationException(); }
	private static DataResult<LocalTimeProperty> validate(LocalTimeProperty.Data data) { throw new UnsupportedOperationException(); }
	public String getValue(ItemStack stack, ClientWorld world, LivingEntity user, int seed, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	private String formatCurrentTime() { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<LocalTimeProperty, String> getType() { throw new UnsupportedOperationException(); }
	public Codec<String> valueCodec() { throw new UnsupportedOperationException(); }
	record Data(String format, String localeId, Optional<TimeZone> timeZone) {
	}
	public LocalTimeProperty() {}
}
