package hidemods.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Client-Brand "vanilla" statt "fabric" (Schicht 1).
@Mixin(targets = "net.minecraft.client.ClientBrandRetriever", remap = false)
public abstract class BrandMixin {
	@Inject(method = "getClientModName", at = @At("HEAD"), cancellable = true)
	private static void hidemods$brand(CallbackInfoReturnable<String> cir) {
		cir.setReturnValue("vanilla");
	}
}
