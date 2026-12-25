package com.example.montazer.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.resources.Identifier;
import com.example.montazer.Hud;

public class HudClient implements ClientModInitializer {

	public static int mana = 50;
	public static int thirst = 100;
	public static int counter = 0;
	public static int stamina = 100;
	public static int heat = 30;

	private static final int[][] BARS = {
			{ 0, 124, 92, 255, 0, 0, 0 },
			{ 1, 124, 92, 255, 4, 0, 0 },
			{ 2, 124, 92, 255, 3, 0, 0 },
			{ 6, 124, 92, 255, 5, 0, 0 }
		};
	private static final String[] LABELS = { "Mana", "Thirst", "Kills", "Stamina", "Heat", "Air", "XP", "Shield" };

	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(Hud.StatsPayload.TYPE, (payload, context) -> {
			context.client().execute(() -> {
				mana = payload.mana();
				thirst = payload.thirst();
				counter = payload.counter();
				stamina = payload.stamina();
				heat = payload.heat();
			});
		});
		net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry.addLast(
			Identifier.fromNamespaceAndPath("montazer", "mf_hud"),
			(net.minecraft.client.gui.GuiGraphicsExtractor gui) -> drawHud(gui));
	}
	private static void drawHud(net.minecraft.client.gui.GuiGraphicsExtractor gui) {
		net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
		if (mc.player == null) return;
		int w = mc.getWindow().getGuiScaledWidth();
		int hgt = mc.getWindow().getGuiScaledHeight();
		for (int[] bar : BARS) {
			int bx;
			int by;
			switch (bar[4]) {
				case 1 -> { bx = w - 74 + bar[5]; by = 4 + bar[6]; }
				case 2 -> { bx = 4 + bar[5]; by = hgt - 24 + bar[6]; }
				case 3 -> { bx = w - 74 + bar[5]; by = hgt - 24 + bar[6]; }
				case 4 -> { bx = w / 2 - 32 + bar[5]; by = 4 + bar[6]; }
				case 5 -> { bx = w / 2 - 32 + bar[5]; by = hgt - 24 + bar[6]; }
				default -> { bx = 4 + bar[5]; by = 4 + bar[6]; }
			}
			int val = valueFor(bar[0]);
			gui.text(mc.font, LABELS[bar[0]] + " " + val, bx, by - 2, 0xFFFFFFFF);
			gui.fill(bx, by + 8, bx + 62, by + 11, 0xAA000000);
			int col = 0xFF000000 | ((bar[1] & 255) << 16) | ((bar[2] & 255) << 8) | (bar[3] & 255);
			gui.fill(bx, by + 8, bx + 2 + (int) (val * 0.6F), by + 11, col);
		}
	}

	private static int valueFor(int src) {
		net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
		return switch (src) {
			case 0 -> mana;
			case 1 -> thirst;
			case 2 -> counter;
			case 3 -> stamina;
			case 4 -> heat;
			case 5 -> mc.player.getAirSupply() * 100 / Math.max(1, mc.player.getMaxAirSupply());
			case 6 -> (int) (mc.player.experienceProgress * 100);
			default -> (int) (mc.player.getAbsorptionAmount() * 10);
		};
	}

}
