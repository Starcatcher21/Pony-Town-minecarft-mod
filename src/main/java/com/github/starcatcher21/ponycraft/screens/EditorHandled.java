package com.github.starcatcher21.ponycraft.screens;

import com.github.starcatcher21.ponycraft.Globals;
import com.github.starcatcher21.ponycraft.PonyCraft;
import com.github.starcatcher21.ponycraft.PonySkin;
import com.github.starcatcher21.ponycraft.SkinManager;
import com.github.starcatcher21.ponycraft.payloads.PonySkinPayload;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.ToIntFunction;

//? fabric {
/*import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
*///?} else {
import net.neoforged.neoforge.network.PacketDistributor;
//?}

public class EditorHandled extends AbstractContainerScreen<EditorScreenHandler> {
    public static Identifier editorTexture = Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/gui/editor.png");

    private ColorEditorList scrollList;

    public EditorHandled(EditorScreenHandler handler, Inventory inventory, Component title) {
        super(handler, inventory, title, 296, 185);
        this.titleLabelX = -10000000;
        this.titleLabelY = -10000000;
        this.inventoryLabelX = -10000000;
        this.inventoryLabelY = -10000000;
    }

    static void sendSkinToServer(PonySkinPayload payload) {
        //? fabric {
        /*ClientPlayNetworking.send(payload);
        *///?} else {
        ClientPacketDistributor.sendToServer(payload);
        //?}
    }

    @Override
    protected void init() {
        super.init();

        int listX = this.leftPos + 100;
        int listY = this.topPos + 15;
        int listWidth = 140;
        int listHeight = 130;
        int itemHeight = 24;

        this.scrollList = new ColorEditorList(this.minecraft, listWidth, listHeight, listY, itemHeight);
        this.scrollList.setX(listX);

        rebuildList();

        this.addRenderableWidget(this.scrollList);
    }

    private void rebuildList() {
        if (this.scrollList == null) return;

        double scrollAmount = this.scrollList.scrollAmount();
        this.scrollList.clearListEntries();

        PonySkin currentSkin = Globals.DefaultPony();
        if (this.minecraft != null && this.minecraft.player != null) {
            String uuid = this.minecraft.player.getStringUUID();
            currentSkin = SkinManager.CACHE.getOrDefault(uuid, Globals.DefaultPony());
        }

        this.scrollList.addListEntry(new ColorInputEntry("Body Color", skin -> skin.BodyColor, (skin, val) -> skin.BodyColor = val));
        this.scrollList.addListEntry(new VariantInputEntry("Mane Variant", skin -> skin.ManeVariant, (skin, val) -> skin.ManeVariant = val, Globals.MANE_VARIANT));

        if (PonySkin.isManeHaveColor(currentSkin.ManeVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Mane Color", skin -> skin.ManeColor, (skin, val) -> skin.ManeColor = val));
        }

        if (PonySkin.isManeHaveSecondColor(currentSkin.ManeVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Mane Color2", skin -> skin.ManeColor2, (skin, val) -> skin.ManeColor2 = val));
        }

        this.scrollList.addListEntry(new VariantInputEntry("Back Mane Variant", skin -> skin.BackManeVariant, (skin, val) -> skin.BackManeVariant = val, Globals.BACK_MANE_VARIANT));
        if (currentSkin.BackManeVariant != 2) {
            this.scrollList.addListEntry(new ColorInputEntry("Back Mane Color", skin -> skin.BackManeColor, (skin, val) -> skin.BackManeColor = val));
        }
        this.scrollList.addListEntry(new VariantInputEntry("Tail Variant", skin -> skin.TailVariant, (skin, val) -> skin.TailVariant = val, Globals.TAIL_VARIANT));
        if (PonySkin.isTailHaveColor(currentSkin.TailVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Tail Color", skin -> skin.TailColor, (skin, val) -> skin.TailColor = val));
        }
        this.scrollList.addListEntry(new VariantInputEntry("Eyes Variant", skin -> skin.EyeVariant, (skin, val) -> skin.EyeVariant = val, Globals.EYES_VARIANT));
        this.scrollList.addListEntry(new ColorInputEntry("Eye Color", skin -> skin.EyeColor, (skin, val) -> skin.EyeColor = val));
        this.scrollList.addListEntry(new VariantInputEntry("Pupil Variant", skin -> skin.PupilVariant, (skin, val) -> skin.PupilVariant = val, Globals.PUPIL_VARIANT));
        this.scrollList.addListEntry(new ColorInputEntry("Pupil Color", skin -> skin.PupilColor, (skin, val) -> skin.PupilColor = val));
        this.scrollList.addListEntry(new VariantInputEntry("Body Patterns", skin -> skin.BodyPatterns, (skin, val) -> skin.BodyPatterns = val, Globals.BODY_PATTERNS));
        if (currentSkin.BodyPatterns != 0) {
            this.scrollList.addListEntry(new ColorInputEntry("Body Accent", skin -> skin.BodyPatternsColors, (skin, val) -> skin.BodyPatternsColors = val));
        }
        this.scrollList.addListEntry(new VariantInputEntry("Hoof Variant", skin -> skin.HoofVariant, (skin, val) -> skin.HoofVariant = val, Globals.HOOF_VARIANTS));
        if (currentSkin.HoofVariant != 0) {
            this.scrollList.addListEntry(new ColorInputEntry("Hoof Color", skin -> skin.HoofColor, (skin, val) -> skin.HoofColor = val));
        }
        this.scrollList.addListEntry(new VariantInputEntry("Wings Variant", skin -> skin.WingsVariant, (skin, val) -> skin.WingsVariant = val, Globals.WINGS_VARIANTS));

        if (PonySkin.isWingsHaveColor(currentSkin.WingsVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Wings Color", skin -> skin.WingsColor, (skin, val) -> skin.WingsColor = val));
        }

        if (PonySkin.isWingsHaveSecondColor(currentSkin.WingsVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Wings Color2", skin -> skin.WingsColor2, (skin, val) -> skin.WingsColor2 = val));
        }

        this.scrollList.addListEntry(new VariantInputEntry("Horn Variant", skin -> skin.HornVariant, (skin, val) -> skin.HornVariant = val, Globals.HORN_VARIANTS));

        if (PonySkin.isHornHaveColor(currentSkin.HornVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Horn Color", skin -> skin.HornColor, (skin, val) -> skin.HornColor = val));
        }

        if (PonySkin.isHornHaveSecondColor(currentSkin.HornVariant)) {
            this.scrollList.addListEntry(new ColorInputEntry("Horn Color2", skin -> skin.HornColor2, (skin, val) -> skin.HornColor2 = val));
        }

        this.scrollList.addListEntry(new CutiemarkPainterEntry("Cutiemark"));

        this.scrollList.setScrollAmount(scrollAmount);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        super.extractBackground(context, mouseX, mouseY, deltaTicks);

        context.blit(RenderPipelines.GUI_TEXTURED, editorTexture, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 296, 296);

        if (this.minecraft != null && this.minecraft.player != null) {
            int xo = this.leftPos;
            int yo = this.topPos;

            InventoryScreen.extractEntityInInventoryFollowsMouse(
                    context,
                    xo + 26, yo + 8, xo + 75, yo + 78,
                    30, 0.0625f,
                    mouseX, mouseY,
                    this.minecraft.player
            );

            EditorHandled.extractEntityInInventoryFollowsMouse(
                    context,
                    xo + 26, yo + 8, xo + 75, yo + 233,
                    30, 0.0625f,
                    mouseX, mouseY,
                    this.minecraft.player
            );
        }
    }

    public static void extractEntityInInventoryFollowsMouse(
            GuiGraphicsExtractor graphics, int x0, int y0, int x1, int y1,
            int size, float offsetY, float mouseX, float mouseY, LivingEntity entity
    ) {
        float centerX = (float) (x0 + x1) / 2.0f;
        float centerY = (float) (y0 + y1) / 2.0f;
        float xAngle = (float) Math.atan((centerX - mouseX) / 40.0f);
        float yAngle = (float) Math.atan((centerY - mouseY) / 40.0f);

        Quaternionf rotation = new Quaternionf()
                .rotateY((float) Math.PI)
                .rotateZ((float) Math.PI);

        Quaternionf xRotation = new Quaternionf().rotateX(yAngle * 20.0f * ((float) Math.PI / 180.0f));
        rotation.mul(xRotation);

        EntityRenderState renderState = EditorHandled.extractRenderState(entity);

        if (renderState instanceof LivingEntityRenderState livingRenderState) {
            livingRenderState.bodyRot = 180.0f - (xAngle * 20.0f);
            livingRenderState.boundingBoxWidth /= livingRenderState.scale;
            livingRenderState.boundingBoxHeight /= livingRenderState.scale;
            livingRenderState.scale = 1.0f;
        }

        Vector3f translation = new Vector3f(0.0f, renderState.boundingBoxHeight / 2.0f + offsetY, 0.0f);
        graphics.entity(renderState, size, translation, rotation, xRotation, x0, y0, x1, y1);
    }

    private static EntityRenderState extractRenderState(LivingEntity entity) {
        EntityRenderDispatcher entityRenderDispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        EntityRenderer renderer = entityRenderDispatcher.getRenderer(entity);
        EntityRenderState renderState = renderer.createRenderState(entity, 1.0f);
        renderState.shadowPieces.clear();
        renderState.outlineColor = 0;
        return renderState;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (this.scrollList != null && this.scrollList.isMouseOver(mouseX, mouseY)) {
            if (this.scrollList.mouseScrolled(mouseX, mouseY, scrollX, scrollY)) {
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (this.getFocused() != null && this.getFocused().keyPressed(event)) {
            return true;
        }

        if (this.scrollList != null) {
            for (ColorEditorList.Entry entry : this.scrollList.children()) {
                if (entry instanceof ColorInputEntry colorEntry && colorEntry.inputField.isFocused()) {
                    if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
                        this.onClose();
                    }
                    return true;
                }
            }
        }

        return super.keyPressed(event);
    }

    public abstract static class EditorListEntry extends ContainerObjectSelectionList.Entry<EditorListEntry> {
    }

    public class ColorEditorList extends ContainerObjectSelectionList<EditorListEntry> {
        public ColorEditorList(Minecraft minecraft, int width, int height, int y, int itemHeight) {
            super(minecraft, width, height, y, itemHeight);
        }

        public int addListEntry(EditorListEntry entry) {
            return super.addEntry(entry);
        }

        public void clearListEntries() {
            super.clearEntries();
        }

        @Override
        public int getRowWidth() {
            return this.width - 16;
        }

        @Override
        public boolean isMouseOver(double mouseX, double mouseY) {
            return mouseX >= (double) this.getX() && mouseX <= (double) (this.getX() + this.width)
                    && mouseY >= (double) this.getY() && mouseY <= (double) (this.getY() + this.height);
        }
    }

    public class ColorInputEntry extends EditorListEntry {
        private final EditBox inputField;
        private final StringWidget textWidget;

        public ColorInputEntry(String labelText, ToIntFunction<PonySkin> getter, BiConsumer<PonySkin, Integer> setter) {
            this.textWidget = new StringWidget(0, 0, 80, 18, Component.literal(labelText), EditorHandled.this.font);
            this.inputField = new EditBox(EditorHandled.this.font, 0, 0, 70, 18, Component.literal(labelText));
            this.inputField.setMaxLength(6);

            if (EditorHandled.this.minecraft != null && EditorHandled.this.minecraft.player != null) {
                String uuid = EditorHandled.this.minecraft.player.getStringUUID();
                PonySkin skin = SkinManager.CACHE.getOrDefault(uuid, Globals.DefaultPony());
                this.inputField.setValue(String.format("%06X", getter.applyAsInt(skin)));
            }

            this.inputField.setResponder(text -> {
                if (EditorHandled.this.minecraft != null && EditorHandled.this.minecraft.player != null) {
                    String uuid = EditorHandled.this.minecraft.player.getStringUUID();
                    PonySkin skin = SkinManager.CACHE.getOrDefault(uuid, Globals.DefaultPony());
                    try {
                        int color = Integer.parseInt(text, 16) & 0xFFFFFF;
                        setter.accept(skin, color);
                        sendSkinToServer(new PonySkinPayload(uuid, skin));
                    } catch (Exception ignored) {
                    }
                }
            });
        }

        @Override
        public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float alpha) {
            int left = this.getContentX();
            int top = this.getContentY();
            int width = this.getContentWidth();

            this.textWidget.setX(left + 5);
            this.textWidget.setY(top + 1);
            this.textWidget.extractRenderState(graphics, mouseX, mouseY, alpha);

            this.inputField.setX(left + width - 65);
            this.inputField.setY(top);
            this.inputField.extractRenderState(graphics, mouseX, mouseY, alpha);
        }

        @Override
        public List<? extends GuiEventListener> children() {
            return Collections.singletonList(this.inputField);
        }

        @Override
        public List<? extends NarratableEntry> narratables() {
            return Collections.singletonList(this.inputField);
        }
    }

    public class VariantInputEntry extends EditorListEntry {
        private final StringWidget textWidget;
        private final Button prevButton;
        private final Button nextButton;
        private final ToIntFunction<PonySkin> getter;
        private final BiConsumer<PonySkin, Integer> setter;
        private final int maxVariants;

        public VariantInputEntry(String labelText, ToIntFunction<PonySkin> getter, BiConsumer<PonySkin, Integer> setter, int maxVariants) {
            this.getter = getter;
            this.setter = setter;
            this.maxVariants = maxVariants;

            this.textWidget = new StringWidget(0, 0, 75, 18, Component.literal(labelText), EditorHandled.this.font);

            this.prevButton = Button.builder(Component.literal("<"), btn -> {
                int prevVariant = (getCurrentVariant() - 1 + this.maxVariants) % this.maxVariants;
                updateVariant(prevVariant);
            }).bounds(0, 0, 20, 18).build();

            this.nextButton = Button.builder(Component.literal(">"), btn -> {
                int nextVariant = (getCurrentVariant() + 1) % this.maxVariants;
                updateVariant(nextVariant);
            }).bounds(0, 0, 20, 18).build();
        }

        private int getCurrentVariant() {
            if (EditorHandled.this.minecraft != null && EditorHandled.this.minecraft.player != null) {
                String uuid = EditorHandled.this.minecraft.player.getStringUUID();
                PonySkin skin = SkinManager.CACHE.getOrDefault(uuid, Globals.DefaultPony());
                return getter.applyAsInt(skin);
            }
            return 0;
        }

        private void updateVariant(int val) {
            if (EditorHandled.this.minecraft != null && EditorHandled.this.minecraft.player != null) {
                String uuid = EditorHandled.this.minecraft.player.getStringUUID();
                PonySkin skin = SkinManager.CACHE.getOrDefault(uuid, Globals.DefaultPony());
                setter.accept(skin, val);
                sendSkinToServer(new PonySkinPayload(uuid, skin));
            }
            rebuildList();
        }

        @Override
        public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float alpha) {
            int left = this.getContentX();
            int top = this.getContentY();
            int width = this.getContentWidth();

            this.textWidget.setX(left + 5);
            this.textWidget.setY(top + 1);
            this.textWidget.extractRenderState(graphics, mouseX, mouseY, alpha);

            this.prevButton.setX(left + width - 50);
            this.prevButton.setY(top);
            this.prevButton.extractRenderState(graphics, mouseX, mouseY, alpha);

            this.nextButton.setX(left + width - 25);
            this.nextButton.setY(top);
            this.nextButton.extractRenderState(graphics, mouseX, mouseY, alpha);
        }

        @Override
        public List<? extends GuiEventListener> children() {
            return Arrays.asList(this.prevButton, this.nextButton);
        }

        @Override
        public List<? extends NarratableEntry> narratables() {
            return Arrays.asList(this.prevButton, this.nextButton);
        }
    }

    public class CutiemarkPainterEntry extends EditorListEntry {
        private final StringWidget textWidget;
        private final Button editButton;

        public CutiemarkPainterEntry(String labelText) {
            this.textWidget = new StringWidget(0, 0, 75, 18, Component.literal(labelText), EditorHandled.this.font);
            this.editButton = Button.builder(Component.literal("Paint"), btn -> {
                if (EditorHandled.this.minecraft != null && EditorHandled.this.minecraft.player != null) {
                    EditorHandled.this.minecraft.setScreenAndShow(
                            new CutiemarkPainterScreen(EditorHandled.this, EditorHandled.this.minecraft.player.getUUID())
                    );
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
}