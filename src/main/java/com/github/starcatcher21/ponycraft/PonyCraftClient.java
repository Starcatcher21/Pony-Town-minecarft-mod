package com.github.starcatcher21.ponycraft;

import com.github.starcatcher21.ponycraft.payloads.PonySkinPayload;
import com.github.starcatcher21.ponycraft.screens.EditorHandled;
import com.github.starcatcher21.ponycraft.screens.EditorScreenHandler;
import com.github.starcatcher21.ponycraft.screens.ScreenHandlerTypes;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

//? fabric {
/*import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
*///?} else {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;
//?}

//? fabric {
/*public class PonyCraftClient implements ClientModInitializer {
	public static final KeyMapping.Category PONYTOWN = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "pony_town")
	);

	@Override
	public void onInitializeClient() {
		MenuScreens.register(ScreenHandlerTypes.EDITOR_HANDLER, EditorHandled::new);

		KeyMapping openEditorKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.ponytown.open_editor",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_J,
				PONYTOWN
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> handleOpenEditorTick(client, openEditorKey));

		ClientPlayNetworking.registerGlobalReceiver(PonySkinPayload.TYPE, (payload, context) ->
				context.client().execute(() -> SkinManager.CACHE.put(payload.playerUuid(), payload.skin()))
		);
		ClientSkinManager.init();
	}
*///?} else {
	@Mod(value = PonyCraft.MOD_ID, dist = Dist.CLIENT)
	public class PonyCraftClient {
	    public static final KeyMapping.Category PONYTOWN = new KeyMapping.Category(
	            Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "pony_town")
	    );
	    private static KeyMapping openEditorKey;
	
	    public PonyCraftClient(IEventBus modBus) {
			ScreenHandlerTypes.MENUS.register(modBus);
			modBus.addListener(this::onRegisterScreens);
	        modBus.addListener(this::onRegisterKeys);
	        modBus.addListener(this::onRegisterClientPayloads);
	        NeoForge.EVENT_BUS.addListener(this::onClientTick);
	        ClientSkinManager.init();
	    }
	
	    private void onRegisterScreens(RegisterMenuScreensEvent event) {
	        event.register(ScreenHandlerTypes.EDITOR_HANDLER_HOLDER.get(), EditorHandled::new);
	    }
	
	    private void onRegisterKeys(RegisterKeyMappingsEvent event) {
	        openEditorKey = new KeyMapping(
	                "key.ponytown.open_editor",
	                InputConstants.Type.KEYSYM,
	                GLFW.GLFW_KEY_J,
	                PONYTOWN
	        );
	        event.register(openEditorKey);
	    }
	
	    private void onRegisterClientPayloads(RegisterClientPayloadHandlersEvent event) {
	        event.register(PonySkinPayload.TYPE, (payload, context) ->
	                context.enqueueWork(() -> SkinManager.CACHE.put(payload.playerUuid(), payload.skin()))
	        );
	    }
	
	    private void onClientTick(ClientTickEvent.Post event) {
	        if (openEditorKey != null) {
	            handleOpenEditorTick(Minecraft.getInstance(), openEditorKey);
	        }
	    }
//?}

	private static void handleOpenEditorTick(Minecraft client, KeyMapping openEditorKey) {
		while (openEditorKey.consumeClick()) {
			if (client.player != null) {
				EditorScreenHandler handler = new EditorScreenHandler(0, client.player.getInventory());
				//? if >=26.1 {
				client.setScreenAndShow(new EditorHandled(handler, client.player.getInventory(), Component.literal("Editor")));
				//?}
			}
		}
	}
}