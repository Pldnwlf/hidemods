package hidemods.mixin;

import hidemods.Filter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Filtert minecraft:register und c:register, damit der Server die Mod-Channels nicht sieht (Schicht 2).
@Mixin(targets = "net.fabricmc.fabric.impl.networking.AbstractChanneledNetworkAddon", remap = false)
public abstract class HideChannelsMixin {
	@ModifyVariable(method = "createRegistrationPayload", at = @At("HEAD"), argsOnly = true)
	private Collection<Object> hidemods$register(Collection<Object> channels) {
		return new ArrayList<>(Filter.apply(channels));
	}

	@ModifyArg(method = "createRegisterPayload", index = 2, at = @At(value = "INVOKE",
		target = "Lnet/fabricmc/fabric/impl/networking/CommonRegisterPayload;<init>(ILjava/lang/String;Ljava/util/Set;)V"))
	private Set<Object> hidemods$commonRegister(Set<Object> channels) {
		return Filter.apply(channels);
	}
}
