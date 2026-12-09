package glam.ardor.roleplayers_atlas.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Since 26.4 the client keeps the server's command tree inside a SuggestionBox, out of reach. */
@Mixin(CommandBox.class)
public interface AccessCommandBox {
	@Accessor("dispatcher")
	CommandDispatcher<?> roleplayers_atlas$dispatcher();
}
