package org.bruskych.remedy_core.client.gui;

import net.minecraft.Util;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

/**
 * Renders a scalable GUI element (window or panel) using Nine-Slice (Nine-Patch) technology.
 * Splits the texture into 9 parts and renders them individually:
 * - 4 corners remain fixed in size and do not distort when scaled.
 * - 4 edges stretch in only one direction (horizontally or vertically).
 * - The center stretches in all directions, filling the remaining space.
 */
public class GuiRenderHelper {
    /**
     * Renders a scalable GUI element using Nine-Slice (Nine-Patch) technology.
     *
     * @param graphics       Minecraft rendering context
     * @param texture        Path to the PNG texture file
     * @param x              X coordinate of the top-left corner on the screen
     * @param y              Y coordinate of the top-left corner on the screen
     * @param width          Total width of the entire panel
     * @param height         Total height of the entire panel
     * @param u              Starting X (U) on the PNG texture itself
     * @param v              Starting Y (V) on the PNG texture itself
     * @param cornerLength   Size of the unscalable corner (in pixels)
     * @param centerLength   Size of the central section on the PNG before stretching
     */
    public static void renderNineSlice(
            GuiGraphics graphics,
            ResourceLocation texture,
            int x,
            int y,
            int width,
            int height,
            int u,
            int v,
            int cornerLength,
            int centerLength
    ) {
        // Sum of corner and center size on the texture (used to shift to the right/bottom edge)
        int cornerAndCenter = cornerLength + centerLength;

        // Width and height of the inner stretchable zone (total width/height minus two corners)
        int innerWidth = width - cornerLength * 2;
        int innerHeight = height - cornerLength * 2;

        // Absolute screen position of the right/bottom edge before the corner starts
        int cornerPlusInnerWidth = cornerLength + innerWidth;
        int cornerPlusInnerHeight = cornerLength + innerHeight;

        // Top-Left corner (fixed size, non-deformable)
        graphics.blit(
                texture,
                x,
                y,
                cornerLength,
                cornerLength,
                u,
                v,
                cornerLength,
                cornerLength,
                256,
                256
        );

        // Top edge (scales along the panel width)
        graphics.blit(
                texture,
                x + cornerLength,
                y,
                innerWidth,
                cornerLength,
                u + cornerLength,
                v,
                centerLength,
                cornerLength,
                256,
                256
        );

        // Top-Right corner (fixed size, non-deformable)
        graphics.blit(
                texture,
                x + cornerPlusInnerWidth,
                y,
                cornerLength,
                cornerLength,
                u + cornerAndCenter,
                v,
                cornerLength,
                cornerLength,
                256,
                256
        );

        // Left edge (scales along the panel height)
        graphics.blit(
                texture,
                x,
                y + cornerLength,
                cornerLength,
                innerHeight,
                u,
                v + cornerLength,
                cornerLength,
                centerLength,
                256,
                256
        );

        // Center area (fills all inner space of the panel)
        graphics.blit(
                texture,
                x + cornerLength,
                y + cornerLength,
                innerWidth,
                innerHeight,
                u + cornerLength,
                v + cornerLength,
                centerLength,
                centerLength,
                256,
                256
        );

        // Right edge (scales along the panel height)
        graphics.blit(
                texture,
                x + cornerPlusInnerWidth,
                y + cornerLength,
                cornerLength,
                innerHeight,
                u + cornerAndCenter,
                v + cornerLength,
                cornerLength,
                centerLength,
                256,
                256
        );

        // Bottom-Left corner (fixed size, non-deformable)
        graphics.blit(
                texture,
                x,
                y + cornerPlusInnerHeight,
                cornerLength,
                cornerLength,
                u,
                v + cornerAndCenter,
                cornerLength,
                cornerLength,
                256,
                256
        );

        // Bottom edge (scales along the panel width)
        graphics.blit(
                texture,
                x + cornerLength,
                y + cornerPlusInnerHeight,
                innerWidth,
                cornerLength,
                u + cornerLength,
                v + cornerAndCenter,
                centerLength,
                cornerLength,
                256,
                256
        );

        // Bottom-Right corner (fixed size, non-deformable)
        graphics.blit(
                texture,
                x + cornerPlusInnerWidth,
                y + cornerPlusInnerHeight,
                cornerLength,
                cornerLength,
                u + cornerAndCenter,
                v + cornerAndCenter,
                cornerLength,
                cornerLength,
                256,
                256
        );
    }

    /**
     * A standard scrolling text display made publicly available for screens.
     */
    public static void renderScrollingString(GuiGraphics graphics, Font font, Component text, int minX, int minY, int maxX, int maxY, int color, boolean dropShadow) {
        int textWidth = font.width(text);
        int yCenter = (minY + maxY - 9) / 2 + 1;
        int boxWidth = maxX - minX;

        if (textWidth > boxWidth) {
            // Text doesn't fit ...
            int overflow = textWidth - boxWidth;
            double time = (double) Util.getMillis() / 1000.0D;
            double scrollSpeed = Math.max((double) overflow * 0.5D, 3.0D);
            double sine = Math.sin((Math.PI / 2D) * Math.cos((Math.PI * 2D) * time / scrollSpeed)) / 2.0D + 0.5D;
            double offset = Mth.lerp(sine, 0.0D, (double) overflow);

            graphics.enableScissor(minX, minY, maxX, maxY);
            graphics.drawString(font, text, minX - (int) offset, yCenter, color, dropShadow);
            graphics.disableScissor();
        } else {
            // Text fit
            int centeredX = (minX + maxX) / 2 - textWidth / 2;
            graphics.drawString(font, text, centeredX, yCenter, color, dropShadow);
        }
    }
}