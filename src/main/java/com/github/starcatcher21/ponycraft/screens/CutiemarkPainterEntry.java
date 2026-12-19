package com.github.starcatcher21.ponycraft.screens;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.network.chat.Component;

import java.util.Collections;
import java.util.List;

public class CutiemarkPainterEntry extends EditorHandled.EditorListEntry {
    private final StringWidget textWidget;
    private final Button editButton;

    public CutiemarkPainterEntry(EditorHandled editor, Font font, Minecraft minecraft, String labelText) {
        this.textWidget = new StringWidget(0, 0, 75, 18, Component.literal(labelText), font);
        this.editButton = Button.builder(Component.literal("Paint"), btn -> {
            if (minecraft != null && minecraft.player != null) {
                //? if >=26.1 {
                minecraft.setScreenAndShow(
                        new CutiemarkPainterScreen(editor, minecraft.player.getUUID())
                );
                //?}
            }
        }).bounds(0, 0, 45, 18).build();
    }

    @Override
    public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float alpha) {
        int left = this.getContentX();
        int top = this.getContentY();
        int width = this.getContentWidth();

        this.textWidget.setX(left + 5);
        this.textWidget.setY(top + 1);
        this.textWidget.extractRenderState(graphics, mouseX, mouseY, alpha);

        this.editButton.setX(left + width - 50);
        this.editButton.setY(top);
        this.editButton.extractRenderState(graphics, mouseX, mouseY, alpha);
    }

    @Override
    public List<? extends GuiEventListener> children() {
        return Collections.singletonList(this.editButton);
    }

    @Override
    public List<? extends NarratableEntry> narratables() {
        return Collections.singletonList(this.editButton);
    }
}