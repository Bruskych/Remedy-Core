package org.bruskych.remedy_core.client.gui.widgets;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import org.bruskych.remedy_core.client.gui.GuiRenderHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * GUI container element (panel) with Nine-Patch texturing support
 * and child widget management automatically bound to its positioning.
 */
@OnlyIn(Dist.CLIENT)
public class PanelWidget {

    private int x, y;
    private final int width, height;
    private final ResourceLocation texture;
    private final int u, v;
    private final int cornerSize, centerSize;

    // List of all internal components (buttons, text blocks, etc.)
    private final List<AbstractWidget> children = new ArrayList<>();

    public PanelWidget(ResourceLocation texture, int x, int y, int width, int height, int u, int v, int cornerSize, int centerSize) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.u = u;
        this.v = v;
        this.cornerSize = cornerSize;
        this.centerSize = centerSize;
    }

    // Updates the panel position (e.g., during screen resize)
    public void setPosition(int x, int y) {
        int deltaX = x - this.x;
        int deltaY = y - this.y;
        this.x = x;
        this.y = y;

        // Shift all child elements along with the panel
        for (AbstractWidget child : children) {
            child.setX(child.getX() + deltaX);
            child.setY(child.getY() + deltaY);
        }
    }

    // Adds a button or other widget INSIDE the panel using RELATIVE coordinates.
    // X and Y are relative to the top-left corner of the panel.
    public <T extends AbstractWidget> T addChild(int relX, int relY, T widget) {
        widget.setX(this.x + relX);
        widget.setY(this.y + relY);

        this.children.add(widget);
        return widget;
    }

    public void clearChildren() {
        this.children.clear();
    }

    // Renders the panel itself and ALL of its children
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Render the panel background
        GuiRenderHelper.renderNineSlice(
                graphics,
                this.texture,
                this.x,
                this.y,
                this.width,
                this.height,
                this.u,
                this.v,
                this.cornerSize,
                this.centerSize
        );

        // Render all child elements (buttons, text) attached to this panel
        for (AbstractWidget child : children) {
            child.render(graphics, mouseX, mouseY, partialTick);
        }
    }

    // Passes mouse clicks to the panel's child elements
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (GuiEventListener child : children) {
            if (child.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }

    // Getters
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }
    public List<AbstractWidget> getChildren() {
        return children;
    }
}
