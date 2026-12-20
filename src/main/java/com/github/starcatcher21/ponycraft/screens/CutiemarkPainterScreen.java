package com.github.starcatcher21.ponycraft.screens;

import com.github.starcatcher21.ponycraft.Globals;
import com.github.starcatcher21.ponycraft.PonyCraft;
import com.github.starcatcher21.ponycraft.PonySkin;
import com.github.starcatcher21.ponycraft.SkinManager;
import com.github.starcatcher21.ponycraft.payloads.PonySkinPayload;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

//? if >=26.3 {
import org.lwjgl.sdl.SDLMouse;
//?} else {
/*import org.lwjgl.glfw.GLFW;
*///?}

import java.util.UUID;

public class CutiemarkPainterScreen extends Screen {
    private static final int GRID_SIZE = 16;
    private static final int CELL_SIZE = 8;

    private final Screen parent;
    private final UUID playerUuid;
    private final int[][] pixels = new int[GRID_SIZE][GRID_SIZE];

    private int paintColor = 0xFFFF55AA;
    private boolean eraserMode = false;
    private boolean painting = false;

    private int gridX;
    private int gridY;
    private EditBox hexBox;

    public CutiemarkPainterScreen(Screen parent, UUID playerUuid) {
        super(Component.literal("Cutiemark Painter"));
        this.parent = parent;
        this.playerUuid = playerUuid;
        loadExistingCutiemark();
    }

    private static boolean isLeftButton(int button) {
        //? if >=26.3 {
        return button == SDLMouse.SDL_BUTTON_LEFT;
        //?} else {
        /*return button == GLFW.GLFW_MOUSE_BUTTON_LEFT;
        *///?}
    }

    private static boolean isRightButton(int button) {
        //? if >=26.3 {
        return button == SDLMouse.SDL_BUTTON_RIGHT;
        //?} else {
        /*return button == GLFW.GLFW_MOUSE_BUTTON_RIGHT;
        *///?}
    }

    private void loadExistingCutiemark() {
        PonySkin skin = SkinManager.CACHE.getOrDefault(this.playerUuid.toString(), Globals.DefaultPony());
        byte[] bytes = skin.getCutiemarkBytes();
        if (bytes == null || bytes.length == 0) return;

        NativeImage img = PonySkin.decodeCutiemark(bytes);
        if (img == null) {
            PonyCraft.LOGGER.warn("Unrecognized cutiemark format ({} bytes)", bytes.length);
            return;
        }
        try (img) {
            int copyW = Math.min(GRID_SIZE, img.getWidth());
            int copyH = Math.min(GRID_SIZE, img.getHeight());
            for (int y = 0; y < copyH; y++) {
                for (int x = 0; x < copyW; x++) {
                    int abgr = img.getPixel(x, y);
                    int a = (abgr >>> 24) & 0xFF;
                    int b = (abgr >>> 16) & 0xFF;
                    int g = (abgr >>> 8) & 0xFF;
                    int r = abgr & 0xFF;
                    pixels[y][x] = (a << 24) | (r << 16) | (g << 8) | b;
                }
            }
        }
    }

    @Override
    protected void init() {
        int canvasPx = GRID_SIZE * CELL_SIZE;
        this.gridX = (this.width - canvasPx) / 2 - 40;
        this.gridY = (this.height - canvasPx) / 2;

        int panelX = this.gridX + canvasPx + 14;
        int panelY = this.gridY;

        this.hexBox = new EditBox(this.font, panelX, panelY, 72, 18, Component.literal("Hex Color"));
        this.hexBox.setMaxLength(6);
        this.hexBox.setValue(String.format("%06X", this.paintColor & 0xFFFFFF));
        this.hexBox.setResponder(text -> {
            try {
                int rgb = Integer.parseInt(text, 16) & 0xFFFFFF;
                this.paintColor = 0xFF000000 | rgb;
                this.eraserMode = false;
            } catch (Exception ignored) {
            }
        });
        this.addRenderableWidget(this.hexBox);

        this.addRenderableWidget(Button.builder(Component.literal("Eraser"), btn -> {
            this.eraserMode = !this.eraserMode;
            btn.setMessage(Component.literal(this.eraserMode ? "Brush" : "Eraser"));
        }).bounds(panelX, panelY + 24, 72, 18).build());

        this.addRenderableWidget(Button.builder(Component.literal("Clear"), btn -> {
            for (int y = 0; y < GRID_SIZE; y++) {
                for (int x = 0; x < GRID_SIZE; x++) {
                    pixels[y][x] = 0;
                }
            }
        }).bounds(panelX, panelY + 46, 72, 18).build());

        this.addRenderableWidget(Button.builder(Component.literal("Save"), btn -> {
            saveCutiemark();
            onClose();
        }).bounds(panelX, panelY + 76, 72, 18).build());

        this.addRenderableWidget(Button.builder(Component.literal("Cancel"), btn -> onClose())
                .bounds(panelX, panelY + 98, 72, 18).build());
    }

    private void saveCutiemark() {
        String uuidStr = this.playerUuid.toString();

        try (NativeImage image = new NativeImage(GRID_SIZE, GRID_SIZE, false)) {
            for (int y = 0; y < GRID_SIZE; y++) {
                for (int x = 0; x < GRID_SIZE; x++) {
                    int argb = pixels[y][x];
                    int a = (argb >>> 24) & 0xFF;
                    int r = (argb >>> 16) & 0xFF;
                    int g = (argb >>> 8) & 0xFF;
                    int b = argb & 0xFF;
                    int abgr = (a << 24) | (b << 16) | (g << 8) | r;
                    image.setPixel(x, y, abgr);
                }
            }

            PonySkin skin = SkinManager.CACHE.getOrDefault(uuidStr, Globals.DefaultPony());
            skin.setCutiemarkFromImage(this.playerUuid, image);

            byte[] verify = skin.getCutiemarkBytes();
            PonyCraft.LOGGER.info("Cutiemark saved: {} bytes",
                    verify == null ? "null" : verify.length);

            SkinManager.CACHE.put(uuidStr, skin);
            EditorHandled.sendSkinToServer(new PonySkinPayload(uuidStr, skin));
        }
    }

    private void paintAt(double mouseX, double mouseY, boolean erase) {
        int gx = (int) ((mouseX - gridX) / CELL_SIZE);
        int gy = (int) ((mouseY - gridY) / CELL_SIZE);
        if (gx >= 0 && gx < GRID_SIZE && gy >= 0 && gy < GRID_SIZE) {
            pixels[gy][gx] = erase ? 0 : this.paintColor;
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (super.mouseClicked(event, doubleClick)) {
            return true;
        }
        if (isLeftButton(event.button()) || isRightButton(event.button())) {
            boolean erase = this.eraserMode || isRightButton(event.button());
            this.painting = true;
            paintAt(event.x(), event.y(), erase);
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (this.painting) {
            boolean erase = this.eraserMode || isRightButton(event.button());
            paintAt(event.x(), event.y(), erase);
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        this.painting = false;
        return super.mouseReleased(event);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float deltaTicks) {
        super.extractBackground(graphics, mouseX, mouseY, deltaTicks);

        int canvasPx = GRID_SIZE * CELL_SIZE;
        graphics.fill(gridX - 1, gridY - 1, gridX + canvasPx + 1, gridY + canvasPx + 1, 0xFF222222);

        for (int y = 0; y < GRID_SIZE; y++) {
            for (int x = 0; x < GRID_SIZE; x++) {
                int x0 = gridX + x * CELL_SIZE;
                int y0 = gridY + y * CELL_SIZE;
                int x1 = x0 + CELL_SIZE;
                int y1 = y0 + CELL_SIZE;

                int checker = ((x + y) & 1) == 0 ? 0xFF4A4A4A : 0xFF383838;
                graphics.fill(x0, y0, x1, y1, checker);

                int color = pixels[y][x];
                if (((color >>> 24) & 0xFF) > 0) {
                    graphics.fill(x0, y0, x1, y1, color);
                }
            }
        }
    }

    @Override
    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.setScreenAndShow(this.parent);
        }
    }
}