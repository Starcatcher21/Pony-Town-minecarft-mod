package com.github.starcatcher21.ponytown;

import com.github.starcatcher21.ponytown.payloads.PonySkinPayload;
import com.github.starcatcher21.ponytown.screens.EditorHandled;
import com.github.starcatcher21.ponytown.screens.EditorScreenHandler;
import com.github.starcatcher21.ponytown.screens.ScreenHandlerTypes;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class PonyTownClient implements ClientModInitializer {
	public static final KeyMapping.Category PONYTOWN = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "pony_town"));
	@Override
	public void onInitializeClient() {
		MenuScreens.register(ScreenHandlerTypes.EDITOR_HANDLER, EditorHandled::new);

		KeyMapping openEditorKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.ponytown.open_editor",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_J,
				PONYTOWN
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openEditorKey.consumeClick()) {
				if (client.player != null) {
					EditorScreenHandler handler = new EditorScreenHandler(0, client.player.getInventory());
					client.setScreenAndShow(new EditorHandled(handler, client.player.getInventory(), Component.literal("Editor")));
				}
			}
		});

		// Receive skin updates from the server
		ClientPlayNetworking.registerGlobalReceiver(PonySkinPayload.TYPE, (payload, context) -> {
			context.client().execute(() -> {
				SkinManager.CACHE.put(payload.playerUuid(), payload.skin());
			});
		});
	}}
