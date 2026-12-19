package com.github.starcatcher21.ponycraft.screens;

import com.github.starcatcher21.ponycraft.PonyCraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;

//? fabric {
/*import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
*///?} else {
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
//?}

public class ScreenHandlerTypes {
    //? fabric {
    /*public static final MenuType<EditorScreenHandler> EDITOR_HANDLER = Registry.register(
            BuiltInRegistries.MENU,
            Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "editor_handler"),
            new MenuType<>(EditorScreenHandler::new, FeatureFlagSet.of())
    );
    *///?} else {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, PonyCraft.MOD_ID);
    public static final DeferredHolder<MenuType<?>, MenuType<EditorScreenHandler>> EDITOR_HANDLER_HOLDER =
            MENUS.register("editor_handler", () -> new MenuType<>(EditorScreenHandler::new, FeatureFlagSet.of()));
    //?}
}