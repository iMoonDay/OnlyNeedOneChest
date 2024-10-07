package com.imoonday.on1chest.screen.widgets;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class ButtonIconWidget extends ClickableWidget {

    private final Map<Integer, Consumer<ButtonIconWidget>> actions = new HashMap<>();
    private final Identifier texture;
    @Nullable
    private final Identifier hoveredTexture;
    private float textureU = 0.0f;
    private float textureV = 0.0f;
    private float hoveredTextureU = 0.0f;
    private float hoveredTextureV = 0.0f;
    private int textureWidth;
    private int textureHeight;

    public ButtonIconWidget(int width, int height, Identifier texture, @Nullable Identifier hoveredTexture) {
        this(0, 0, width, height, texture, hoveredTexture);
    }

    public ButtonIconWidget(int x, int y, int width, int height, Identifier texture, @Nullable Identifier hoveredTexture) {
        super(x, y, width, height, ScreenTexts.EMPTY);
        this.texture = texture;
        this.hoveredTexture = hoveredTexture;
        this.textureWidth = width;
        this.textureHeight = height;
    }

    public float getTextureU() {
        return textureU;
    }

    public void setTextureU(float textureU) {
        this.textureU = textureU;
    }

    public float getTextureV() {
        return textureV;
    }

    public void setTextureV(float textureV) {
        this.textureV = textureV;
    }

    public float getHoveredTextureU() {
        return hoveredTextureU;
    }

    public void setHoveredTextureU(float hoveredTextureU) {
        this.hoveredTextureU = hoveredTextureU;
    }

    public float getHoveredTextureV() {
        return hoveredTextureV;
    }

    public void setHoveredTextureV(float hoveredTextureV) {
        this.hoveredTextureV = hoveredTextureV;
    }

    public int getTextureWidth() {
        return textureWidth;
    }

    public void setTextureWidth(int textureWidth) {
        this.textureWidth = textureWidth;
    }

    public int getTextureHeight() {
        return textureHeight;
    }

    public void setTextureHeight(int textureHeight) {
        this.textureHeight = textureHeight;
    }

    public ButtonIconWidget addClickAction(int button, Consumer<ButtonIconWidget> action) {
        this.actions.put(button, action);
        return this;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.active || !this.visible) {
            return false;
        }
        if (this.clicked(mouseX, mouseY)) {
            Consumer<ButtonIconWidget> action = this.actions.get(button);
            if (action != null) {
                this.playDownSound(MinecraftClient.getInstance().getSoundManager());
                action.accept(this);
                return true;
            }
        }
        return false;
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {

    }

    @Override
    public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        int i = this.getWidth();
        int j = this.getHeight();
        int x = this.getX();
        int y = this.getY();
        int textureWidth = getTextureWidth();
        int textureHeight = getTextureHeight();
        if (this.hoveredTexture != null && this.isMouseOver(mouseX, mouseY)) {
            context.drawTexture(this.hoveredTexture, x, y, getHoveredTextureU(), getHoveredTextureV(), i, j, textureWidth, textureHeight);
        } else {
            context.drawTexture(this.texture, x, y, getTextureU(), getTextureV(), i, j, textureWidth, textureHeight);
        }
    }
}
