package com.github.starcatcher21.ponytown.screens;

import com.github.starcatcher21.ponytown.PonyTown;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;

public class ScreenHandlerTypes {
    public static final MenuType<EditorScreenHandler> EDITOR_HANDLER = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "editor_handler"), new MenuType<>(EditorScreenHandler::new, FeatureFlagSet.of()));
}
