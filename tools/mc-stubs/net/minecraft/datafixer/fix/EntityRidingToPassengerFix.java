package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.datafixers.util.Unit;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class EntityRidingToPassengerFix extends DataFix {
	public EntityRidingToPassengerFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <OldEntityTree, NewEntityTree, Entity>TypeRewriteRule fixEntityTree(Schema inputSchema, Schema outputSchema, Type<OldEntityTree> inputEntityTreeType, Type<NewEntityTree> outputEntityTreeType, Type<Entity> inputEntityType) { throw new UnsupportedOperationException(); }
	public EntityRidingToPassengerFix() {}
}
