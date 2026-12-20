package com.github.starcatcher21.ponycraft.screens;

import com.github.starcatcher21.ponycraft.PonyCraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.network.codec.StreamCodec;

//? fabric {
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
//?} else {
/*import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
*///?}

public class ScreenHandlerTypes {
    //? fabric {
    public static final ExtendedMenuType<EditorScreenHandler, Void> EDITOR_HANDLER =
            new ExtendedMenuType<>(
                    (syncId, inventory, data) -> new EditorScreenHandler(syncId, inventory),
                    StreamCodec.unit(null)
            );

    static {
        Registry.register(
                BuiltInRegistries.MENU,
                Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "editor_handler"),
                EDITOR_HANDLER
        );
    }
    //?} else {
    /*public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, PonyCraft.MOD_ID);
    public static final DeferredHolder<MenuType<?>, MenuType<EditorScreenHandler>> EDITOR_HANDLER_HOLDER =
            MENUS.register("editor_handler", () -> new MenuType<>(EditorScreenHandler::new, FeatureFlagSet.of()));
    *///?}
}