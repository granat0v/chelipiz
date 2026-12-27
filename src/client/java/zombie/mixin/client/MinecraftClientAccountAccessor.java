package zombie.mixin.client;

import com.mojang.authlib.yggdrasil.ProfileResult;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.concurrent.CompletableFuture;

/** Session switching for the account manager. */
@Mixin(MinecraftClient.class)
public interface MinecraftClientAccountAccessor {
    @Mutable
    @Accessor("session")
    void zombie$setSession(Session session);

    @Accessor("gameProfileFuture")
    CompletableFuture<ProfileResult> zombie$getGameProfileFuture();

    @Mutable
    @Accessor("gameProfileFuture")
    void zombie$setGameProfileFuture(CompletableFuture<ProfileResult> future);

    @Accessor("profileKeys")
    ProfileKeys zombie$getProfileKeys();

    @Mutable
    @Accessor("profileKeys")
    void zombie$setProfileKeys(ProfileKeys keys);
}
