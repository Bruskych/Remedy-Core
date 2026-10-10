package org.bruskych.remedy_core.client.gui.widgets;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

import org.bruskych.remedy_core.client.gui.GuiRenderHelper;

/**
 * A custom button rendered using Nine-Slice technology.
 * Allows the button to dynamically stretch to fit any text size without distorting the border.
 */
@OnlyIn(Dist.CLIENT)
public class NineSliceButton extends Button {
    private final ResourceLocation texture;
    private final int cornerSize;
    private final int centerSize;
    private final int textureU;
    private final int textureV;
    private final int activeTextColor;
    private final int inactiveTextColor;

    /**
     * Hidden constructor.
     * Button instances must be created exclusively using the Builder pattern.
     */
    protected NineSliceButton(Builder builder) {
        super(builder.x, builder.y, builder.width, builder.height, builder.message, builder.onPress, DEFAULT_NARRATION);
        this.texture = builder.texture;
        this.cornerSize = builder.cornerSize;
        this.centerSize = builder.centerSize;
        this.textureU = builder.textureU;
        this.textureV = builder.textureV;
        this.activeTextColor = builder.activeTextColor;
        this.inactiveTextColor = builder.inactiveTextColor;
    }

    /**
     * The primary method for rendering the widget on the screen.
     * Called by the game engine every frame.
     */
    @Override
    protected void renderWidget(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        int stateVOffset = 0;

        if (!this.active) {
            // The button - disabled (3 texture)
            stateVOffset = this.height * 2;
        } else if (this.isHoveredOrFocused()) {
            // The cursor was placed on the button (2 texture)
            stateVOffset = this.height;
        }
        // Otherwise stateVOffset = 0 (1 texture)

        GuiRenderHelper.renderNineSlice(
                guiGraphics, this.texture,
                this.getX(), this.getY(),
                this.width, this.height,
                this.textureU, this.textureV + stateVOffset,
                this.cornerSize, this.centerSize
        );

        // Text color: white if the button is active, or gray if disabled
        int textColor = this.active ? this.activeTextColor : this.inactiveTextColor;

        // Y-coordinate for centering text (vanilla font height is ~8 pixels)
        int yCenter = this.getY() + (this.height - 8) / 2;

        // Render the text exactly in the center of the button.
        guiGraphics.drawCenteredString(Minecraft.getInstance().font, this.getMessage(), this.getX() + this.width / 2, yCenter, textColor);
    }

    /**
     * Entry point for creating a new button.
     */
    public static Builder builder(Component message, ResourceLocation texture, OnPress onPress) {
        return new Builder(message, texture, onPress);
    }

    /**
     * A helper class (Builder pattern) for convenient, step-by-step button configuration.
     */
    @OnlyIn(Dist.CLIENT)
    public static class Builder {

        // Mandatory parameters
        private final Component message;
        private final ResourceLocation texture;
        private final OnPress onPress;

        // Default on-screen position and size
        private int x = 0;
        private int y = 0;
        private int width = 150;
        private int height = 20;

        // Default texture slicing settings
        private int cornerSize = 4;
        private int centerSize = 1;

        // Default texture coordinates in the file
        private int textureU = 0;
        private int textureV = 0;

        // Default text colors (White for active, Gray for disabled)
        private int activeTextColor = 16777215;
        private int inactiveTextColor = 10526880;

        /**
         * Initializes the basic parameters without which the button cannot function.
         */
        public Builder(Component message, ResourceLocation texture, OnPress onPress) {
            this.message = message;
            this.texture = texture;
            this.onPress = onPress;
        }

        /**
         * Sets the position and size of the button on the screen.
         */
        public Builder bounds(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            return this;
        }

        /**
         * Configures Nine-Slice settings.
         */
        public Builder sliceParams(int cornerSize, int centerSize) {
            this.cornerSize = cornerSize;
            this.centerSize = centerSize;
            return this;
        }

        /**
         * Specifies the exact coordinates of the button texture's starting point within the master file (sprite sheet).
         */
        public Builder uv(int u, int v) {
            this.textureU = u;
            this.textureV = v;
            return this;
        }

        /**
         * Sets custom text colors (in decimal RGB format).
         */
        public Builder textColors(int activeColor, int inactiveColor) {
            this.activeTextColor = activeColor;
            this.inactiveTextColor = inactiveColor;
            return this;
        }

        /**
         * Completes the configuration and assembles the finished button object for addition to the screen.
         */
        public NineSliceButton build() {
            return new NineSliceButton(this);
        }
    }
}