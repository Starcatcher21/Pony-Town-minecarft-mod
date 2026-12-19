package com.github.starcatcher21.ponycraft.screens;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;

public class EditorScreenHandler extends AbstractContainerMenu {
    private final ContainerLevelAccess context;

    public EditorScreenHandler(int syncId, Inventory playerInventory) {
        this(syncId, playerInventory, ContainerLevelAccess.NULL);
    }

    public EditorScreenHandler(int syncId, Inventory playerInventory, ContainerLevelAccess context) {
        //? if fabric {
        /*super(ScreenHandlerTypes.EDITOR_HANDLER, syncId);
        *///? } else {
        super(ScreenHandlerTypes.EDITOR_HANDLER_HOLDER.get(), syncId);
        //? }
        this.context = context;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}