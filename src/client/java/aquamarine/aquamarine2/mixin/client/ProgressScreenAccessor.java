package aquamarine.aquamarine2.mixin.client;

import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Title, task and progress of the generic progress screen, for our loader. */
@Mixin(ProgressScreen.class)
public interface ProgressScreenAccessor {
    @Accessor("title")
    Text aquamarine$getTitle();

    @Accessor("task")
    Text aquamarine$getTask();

    @Accessor("progress")
    int aquamarine$getProgress();

    @Accessor("done")
    boolean aquamarine$isDone();
}
