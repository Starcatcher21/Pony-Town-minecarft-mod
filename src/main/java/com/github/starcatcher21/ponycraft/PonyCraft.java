package com.github.starcatcher21.ponycraft;

import com.github.starcatcher21.ponycraft.payloads.PonySkinPayload;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? fabric {
/*import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
*///?} else {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
//?}

//? fabric {
/*public class PonyCraft implements ModInitializer {
	*///?} else {
	@Mod(PonyCraft.MOD_ID)
	public class PonyCraft {
//?}
	public static final String MOD_ID = "ponycraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	//? fabric {
	/*@Override
	public void onInitialize() {
		SkinManager.init();

		PayloadTypeRegistry.clientboundPlay().register(PonySkinPayload.TYPE, PonySkinPayload.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(PonySkinPayload.TYPE, PonySkinPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(PonySkinPayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			syncAndSaveSkin(player, payload.skin());
		});

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer joinedPlayer = handler.getPlayer();
			SkinManager.CACHE.forEach((uuid, skin) ->
					ServerPlayNetworking.send(joinedPlayer, new PonySkinPayload(uuid, skin))
			);
		});

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
				registerCommands(dispatcher)
		);
	}
	*///?} else {
	public PonyCraft(IEventBus modBus) {
	    SkinManager.init();
	    modBus.addListener(this::onRegisterPayloads);
	    NeoForge.EVENT_BUS.addListener(this::onRegisterCommands);
	    NeoForge.EVENT_BUS.addListener(this::onPlayerLoggedIn);
	}
	
	private void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
	    PayloadRegistrar registrar = event.registrar("1");
	    registrar.playBidirectional(
	            PonySkinPayload.TYPE,
	            PonySkinPayload.CODEC,
	            (payload, context) -> context.enqueueWork(() -> {
	                if (context.player() instanceof ServerPlayer player) {
	                    syncAndSaveSkin(player, payload.skin());
	                }
	            })
	    );
	}
	
	private void onRegisterCommands(RegisterCommandsEvent event) {
	    registerCommands(event.getDispatcher());
	}
	
	private void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
	    if (event.getEntity() instanceof ServerPlayer joinedPlayer) {
	        SkinManager.CACHE.forEach((uuid, skin) -> {
				try {
					PacketDistributor.sendToPlayer(joinedPlayer, new PonySkinPayload(uuid, skin));
				} catch (Exception ignored) {}
			}
	        );
	    }
	}
	//?}

	private static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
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
	}

	private static void syncAndSaveSkin(ServerPlayer player, PonySkin skin) {
		String uuid = player.getUUID().toString();
		SkinManager.CACHE.put(uuid, skin);
		SkinManager.saveSkins();

		PonySkinPayload payload = new PonySkinPayload(uuid, skin);
		//? fabric {
		/*for (ServerPlayer p : player.level().getServer().getPlayerList().getPlayers()) {
			ServerPlayNetworking.send(p, payload);
		}
		*///?} else {
		PacketDistributor.sendToAllPlayers(payload);
		//?}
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

		PonySkin currentSkin = SkinManager.getOrCreate(player.getUUID().toString());
		String base64Preset = SkinManager.skinToBase64(currentSkin);
		ClientSkinManager.CLIENT_PRESETS.put(presetName, base64Preset);
		ClientSkinManager.saveClientPresets();

		source.sendSystemMessage(Component.literal(String.format("Preset '%s' saved successfully!", presetName)));
		return 1;
	}

	private static int handleLoadPreset(CommandContext<CommandSourceStack> context, String presetName) {
		CommandSourceStack source = context.getSource();
		if (!(source.getEntity() instanceof ServerPlayer player)) {
			source.sendSystemMessage(Component.literal("Only players can execute this command!"));
			return 0;
		}

		String base64Preset = ClientSkinManager.CLIENT_PRESETS.get(presetName);
		if (base64Preset == null) {
			source.sendSystemMessage(Component.literal(String.format("Preset '%s' not found!", presetName)));
			return 0;
		}

		try {
			PonySkin loadedSkin = SkinManager.skinFromBase64(base64Preset);
			syncAndSaveSkin(player, loadedSkin);
			source.sendSystemMessage(Component.literal(String.format("Preset '%s' loaded!", presetName)));
			return 1;
		} catch (Exception e) {
			source.sendSystemMessage(Component.literal("Failed to load preset: Invalid or corrupted preset data!"));
			LOGGER.error("Failed decoding preset base64 string", e);
			return 0;
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}