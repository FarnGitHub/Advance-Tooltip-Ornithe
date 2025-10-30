package farn.AdvanceTooltip.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import farn.AdvanceTooltip.AdvanceToolTipPlus;
import net.minecraft.client.gui.screen.inventory.menu.InventoryMenuScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.slot.InventorySlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryMenuScreen.class)
public abstract class InventoryMenuScreenMixin {

	@Shadow
	protected int backgroundWidth;
	@Shadow
	protected int backgroundHeight;

	@Shadow
	abstract InventorySlot getHoveredSlot(int mouseX, int mouseY);

	@Inject(method="render", at = @At(value="INVOKE", target = "Lnet/minecraft/client/gui/screen/inventory/menu/InventoryMenuScreen;drawForeground()V"))
	private void advancetooltip_renderToolTip(int mouseX, int mouseY, float tickDelta, CallbackInfo ci) {
		InventorySlot hoveredSlot = getHoveredSlot(mouseX, mouseY);
		if (AdvanceToolTipPlus.mc.player.inventory.getCursorStack() == null && hoveredSlot != null && hoveredSlot.hasStack()) {
			InventoryMenuScreen screen = (InventoryMenuScreen) (Object) this;
			int left = (screen.width - backgroundWidth) / 2;
			int right = (screen.height - backgroundHeight) / 2;
			try {
				AdvanceToolTipPlus.renderTooltip(screen, hoveredSlot, mouseX, mouseY, left, right);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@ModifyExpressionValue(
			method = "render",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/slot/InventorySlot;hasStack()Z")
	)
	private boolean advancetooltip_cancelOriginal(boolean original) {
		return false;
	}
}
