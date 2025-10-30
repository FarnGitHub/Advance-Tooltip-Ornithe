package farn.AdvanceTooltip;

import farn.AdvanceTooltip.config.ATTConfig;
import farn.AdvanceTooltip.config.ATTLangOption;
import farn.AdvanceTooltip.mixin.GuiElementAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.inventory.slot.InventorySlot;
import net.minecraft.item.*;
import net.minecraft.locale.LanguageManager;
import net.minecraft.util.math.MathHelper;
import net.ornithemc.osl.lifecycle.api.MinecraftEvents;

import java.util.ArrayList;
import java.util.List;

public class AdvanceToolTipPlus implements ClientModInitializer {

	public static Minecraft mc;
	private static List<String> lines = new ArrayList<>();
	private static List<Integer> colors = new ArrayList<>();

	public void onInitializeClient() {
		MinecraftEvents.START.register(minecraft -> {
			this.mc = minecraft;
			ATTConfig.readConfig();

		});
		MinecraftEvents.READY_WORLD.register(minecraft ->{
			if(ATTConfig.giveDebugItem && minecraft.player != null) {
				insertStackOrDrop(new ItemStack(Item.CLOCK));
				insertStackOrDrop(new ItemStack(Item.COMPASS));
				insertStackOrDrop(new ItemStack(Item.PORKCHOP));
				insertStackOrDrop(new ItemStack(Item.RECORD_CAT));
				insertStackOrDrop(new ItemStack(Item.DIAMOND_AXE));
			}
		});
	}

	private static void insertStackOrDrop(ItemStack stack) {
		if(!mc.player.inventory.insertStack(stack)) {
			mc.player.dropItem(stack);
		}
	}

	public static void renderTooltip(Screen screen, InventorySlot slot, int mouseX, int mouseY, int left, int right) {
		LanguageManager lang = LanguageManager.getInstance();
		ItemStack stack = slot.getStack();
		String name = lang.translateName(stack.getTranslationKey()).trim();
		addText(name, 0xFFFFFF);

		if (stack.getItem().id == Item.COMPASS.id) {
			String compassText;
			if (mc.world.dimension.isNether) {
				compassText = ATTLangOption.COMPASS_SPINNING.getLang();
			} else {
				int spawnX = MathHelper.floor(mc.world.getSpawnPoint().x);
				int spawnZ = MathHelper.floor(mc.world.getSpawnPoint().z);
				compassText = String.format(ATTLangOption.COMPASS_POINTING.getLang(), spawnX, spawnZ);
			}
			addText(compassText, -6250336);
		} else if (stack.itemId == Item.CLOCK.id) {
			float time = (mc.world.getTimeOfDay(1.0F) * 24.0F + 12.0F) % 24.0F;
			int hours = (int) Math.floor(time);
			int minutes = (int) Math.floor(time * 60.0F) - hours * 60;
			addText(String.format(ATTLangOption.CLOCK_TIME.getLang(), hours, minutes), -6250336);
		} else if (stack.getItem() instanceof FoodItem) {
			addText(String.format(ATTLangOption.FOOD_HEAL.getLang(), ((FoodItem) stack.getItem()).getHungerPoints()), 5592575);
		} else if (stack.getItem() instanceof MusicDiscItem) {
			String discName = ((MusicDiscItem) stack.getItem()).recordType;
			discName = discName.substring(0, 1).toUpperCase() + discName.substring(1);
			addText(String.format(ATTLangOption.MUSIC.getLang(), discName), -6250336);
		} else {
			int damage = stack.getAttackDamage(null);
			if (damage != 1) {
				addText(String.format(ATTLangOption.TOOL_DAMAGE.getLang(), damage), 5592575);
			}

			if (stack.isDamageable()) {
				String durability = String.format(ATTLangOption.DURABILITY.getLang(), ATTConfig.formatDurability(stack.getMaxDamage() - stack.getDamage(), stack.getMaxDamage()));
				addText(durability, -6250336);
			}
		}

		int tooltipX = mouseX - left + 12;
		int tooltipY = mouseY - right - 12;
		drawTooltip(screen, tooltipX, tooltipY);
		lines.clear();
		colors.clear();
	}

	public static void drawTooltip(Screen screen, int x, int y) {
		if (lines.isEmpty()) return;


		int width = 0;
		for (String line : lines) {
			int lineWidth = mc.textRenderer.getWidth(line);
			if (lineWidth > width) width = lineWidth;
		}

		int height = lines.size() * 8 + (lines.size() - 1) * 2;

		if (x + width > screen.width) {
			x -= 28 + width;
		}
		if (y + height + 6 > screen.height) {
			y = screen.height - height - 6;
		}

		if(ATTConfig.modernStyle) {
			drawTooltipBackground(screen, x, y, width, height);
		} else {
			fillGradient(screen,x - 3, y - 3, x + width + 3, y + height + 3, -1073741824, -1073741824);
		}

		int yOffset = 0;
		for (int i = 0; i < lines.size(); i++) {
			if(i != 0) {
				yOffset += 8 + 2;
			}
			mc.textRenderer.drawWithShadow(lines.get(i), x, y + yOffset, colors.get(i));
		}
	}

	public static void drawTooltipBackground(Screen screen, int x, int y, int width, int height) {
		int bgColor = 0xFE000000;
		int borderStart = 0x505050FF;
		int borderEnd = (borderStart & 0x00FFFFFE) >> 1 | (borderStart & 0xFF000000);

		fillGradient(screen, x - 3, y - 4, x + width + 3, y - 3, bgColor, bgColor);
		fillGradient(screen, x - 3, y + height + 3, x + width + 3, y + height + 4, bgColor, bgColor);
		fillGradient(screen, x - 3, y - 3, x + width + 3, y + height + 3, bgColor, bgColor);
		fillGradient(screen, x - 4, y - 3, x - 3, y + height + 3, bgColor, bgColor);
		fillGradient(screen, x + width + 3, y - 3, x + width + 4, y + height + 3, bgColor, bgColor);

		fillGradient(screen, x - 3, y - 2, x - 2, y + height + 2, borderStart, borderEnd);
		fillGradient(screen, x + width + 2, y - 2, x + width + 3, y + height + 2, borderStart, borderEnd);
		fillGradient(screen, x - 3, y - 3, x + width + 3, y - 2, borderStart, borderStart);
		fillGradient(screen, x - 3, y + height + 2, x + width + 3, y + height + 3, borderEnd, borderEnd);
	}

	public static void addText(String text, int color) {
		lines.add(text);
		colors.add(color);
	}

	public static void fillGradient(Screen screen, int x1, int y1, int x2, int y2, int color1, int color2) {
		((GuiElementAccessor)screen).invokeFillGradient(x1, y1, x2, y2, color1, color2);
	}
}
