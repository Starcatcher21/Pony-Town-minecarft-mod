package com.github.starcatcher21.ponytown;

import com.github.starcatcher21.ponytown.payloads.PonySkinPayload;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.minecraft.server.commands.ServerPackCommand;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class PonyTown implements ModInitializer {
	public static final String MOD_ID = "pony-town";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Initialize server-side storage
		SkinManager.init();

		// Register Custom Payload Codec
		PayloadTypeRegistry.clientboundPlay().register(PonySkinPayload.TYPE, PonySkinPayload.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(PonySkinPayload.TYPE, PonySkinPayload.CODEC);

		// Handle client-sent skin edits (from GUI or commands)
		ServerPlayNetworking.registerGlobalReceiver(PonySkinPayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			String uuid = player.getUUID().toString();

			// Store in server memory and save to disk
			SkinManager.CACHE.put(uuid, payload.skin());
			SkinManager.saveSkins();

			// Sync new skin to all online players
			PonySkinPayload syncPayload = new PonySkinPayload(uuid, payload.skin());
			for (ServerPlayer p : player.level().getServer().getPlayerList().getPlayers()) {
				ServerPlayNetworking.send(p, syncPayload);
			}
		});

		// Sync existing skins to newly joined players
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer joinedPlayer = handler.getPlayer();

			// Send all cached skins to joined player
			SkinManager.CACHE.forEach((uuid, skin) -> {
				ServerPlayNetworking.send(joinedPlayer, new PonySkinPayload(uuid, skin));
			});
		});

		// Register Commands
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(Commands.literal("color")
					.then(Commands.literal("body").then(Commands.argument("hexColor", StringArgumentType.word()).executes(c -> handlePonyColor(c, "body"))))
					.then(Commands.literal("tail").then(Commands.argument("hexColor", StringArgumentType.word()).executes(c -> handlePonyColor(c, "tail"))))
					.then(Commands.literal("mane").then(Commands.argument("hexColor", StringArgumentType.word()).executes(c -> handlePonyColor(c, "mane"))))
					.then(Commands.literal("eyes").then(Commands.argument("hexColor", StringArgumentType.word()).executes(c -> handlePonyColor(c, "eyes"))))
					.then(Commands.literal("pupil").then(Commands.argument("hexColor", StringArgumentType.word()).executes(c -> handlePonyColor(c, "pupil"))))
			);
			dispatcher.register(Commands.literal("variant")
					.then(Commands.literal("tail").then(Commands.argument("variant", IntegerArgumentType.integer()).executes(c -> handlePonyVariant(c, "tail"))))
					.then(Commands.literal("mane").then(Commands.argument("variant", IntegerArgumentType.integer()).executes(c -> handlePonyVariant(c, "mane"))))
					.then(Commands.literal("eyes").then(Commands.argument("variant", IntegerArgumentType.integer()).executes(c -> handlePonyVariant(c, "eyes"))))
					.then(Commands.literal("pupil").then(Commands.argument("variant", IntegerArgumentType.integer()).executes(c -> handlePonyVariant(c, "pupil"))))
			);
			dispatcher.register(Commands.literal("ponypreset")
					.then(Commands.literal("save")
							.then(Commands.argument("presetName", StringArgumentType.word())
									.executes(c -> handleSavePreset(c, StringArgumentType.getString(c, "presetName")))
							)
					)
					.then(Commands.literal("load")
							.then(Commands.argument("presetName", StringArgumentType.word())
									.executes(c -> handleLoadPreset(c, StringArgumentType.getString(c, "presetName")))
							)
					)
			);
		});
	}

	private static void syncAndSaveSkin(ServerPlayer player, PonySkin skin) {
		String uuid = player.getUUID().toString();
		SkinManager.CACHE.put(uuid, skin);
		SkinManager.saveSkins();

		PonySkinPayload payload = new PonySkinPayload(uuid, skin);
		for (ServerPlayer p : player.level().getServer().getPlayerList().getPlayers()) {
			ServerPlayNetworking.send(p, payload);
		}
	}

	private static int handlePonyColor(CommandContext<CommandSourceStack> context, String part) {
		CommandSourceStack source = context.getSource();
		if (!(source.getEntity() instanceof ServerPlayer player)) {
			source.sendSystemMessage(Component.literal("Only players can execute this command!"));
			return 0;
		}

		String hexInput = StringArgumentType.getString(context, "hexColor");
		try {
			int color = Integer.parseInt(hexInput, 16) & 0xFFFFFF;
			PonySkin skin = SkinManager.getOrCreate(player.getUUID().toString());

			if ("body".equals(part)) skin.BodyColor = color;
			else if ("tail".equals(part)) skin.TailColor = color;
			else if ("mane".equals(part)) skin.ManeColor = color;
			else if ("eyes".equals(part)) skin.EyeColor = color;
			else if ("pupil".equals(part)) skin.PupilColor = color;

			syncAndSaveSkin(player, skin);

			source.sendSystemMessage(Component.literal(String.format("Pony %s color updated to #%06X for %s", part, color, player.getName().getString())));
			return 1;
		} catch (NumberFormatException e) {
			source.sendSystemMessage(Component.literal("Invalid hex color format! Use RRGGBB"));
			return 0;
		}
	}

	private static int handlePonyVariant(CommandContext<CommandSourceStack> context, String part) {
		CommandSourceStack source = context.getSource();
		if (!(source.getEntity() instanceof ServerPlayer player)) {
			source.sendSystemMessage(Component.literal("Only players can execute this command!"));
			return 0;
		}

		PonySkin skin = SkinManager.getOrCreate(player.getUUID().toString());
		int variant = IntegerArgumentType.getInteger(context, "variant");

		if ("tail".equals(part)) skin.TailVariant = variant;
		else if ("mane".equals(part)) skin.ManeVariant = variant;
		else if ("eyes".equals(part)) skin.EyeVariant = variant;
		else if ("pupil".equals(part)) skin.PupilVariant = variant;

		syncAndSaveSkin(player, skin);

		source.sendSystemMessage(Component.literal(String.format("Pony %s variant updated for %s", part, player.getName().getString())));
		return 1;
	}

	private static int handleSavePreset(CommandContext<CommandSourceStack> context, String presetName) {
		CommandSourceStack source = context.getSource();
		if (!(source.getEntity() instanceof ServerPlayer player)) {
			source.sendSystemMessage(Component.literal("Only players can execute this command!"));
			return 0;
		}

		// 1. Fetch current skin
		PonySkin currentSkin = SkinManager.getOrCreate(player.getUUID().toString());

		// 2. Encode to Base64 JSON
		String base64Preset = SkinManager.skinToBase64(currentSkin);

		// 3. Save to Client Presets Map & File
		SkinManager.CLIENT_PRESETS.put(presetName, base64Preset);
		SkinManager.saveClientPresets();

		source.sendSystemMessage(Component.literal(String.format("Preset '%s' saved successfully!", presetName)));
		return 1;
	}

	private static int handleLoadPreset(CommandContext<CommandSourceStack> context, String presetName) {
		CommandSourceStack source = context.getSource();
		if (!(source.getEntity() instanceof ServerPlayer player)) {
			source.sendSystemMessage(Component.literal("Only players can execute this command!"));
			return 0;
		}

		// 1. Check if preset exists
		String base64Preset = SkinManager.CLIENT_PRESETS.get(presetName);
		if (base64Preset == null) {
			source.sendSystemMessage(Component.literal(String.format("Preset '%s' not found!", presetName)));
			return 0;
		}

		try {
			// 2. Decode from Base64
			PonySkin loadedSkin = SkinManager.skinFromBase64(base64Preset);

			// 3. Update active skin and network sync
			syncAndSaveSkin(player, loadedSkin);

			source.sendSystemMessage(Component.literal(String.format("Preset '%s' loaded!", presetName)));
			return 1;
		} catch (Exception e) {
			source.sendSystemMessage(Component.literal("Failed to load preset: Invalid or corrupted preset data!"));
			PonyTown.LOGGER.error("Failed decoding preset base64 string", e);
			return 0;
		}
	}
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
