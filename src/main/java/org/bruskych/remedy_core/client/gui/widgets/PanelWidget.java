package org.bruskych.remedy_core.client.gui.widgets;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.resources.ResourceLocation;
import org.bruskych.remedy_core.client.gui.GuiRenderHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Контейнерный элемент интерфейса (панель) с поддержкой Nine-Patch текстурирования
 * и управлением дочерними виджетами, автоматически привязанными к её позиционированию.
 */
public class PanelWidget {

    private int x, y;
    private final int width, height;
    private final ResourceLocation texture;
    private final int u, v;
    private final int cornerSize, centerSize;

    // Список всех внутренних компонентов (кнопки, текстовые блоки и т.д.)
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

    // Обновление позиции панели (например, при resize экрана)
    public void setPosition(int x, int y) {
        int deltaX = x - this.x;
        int deltaY = y - this.y;
        this.x = x;
        this.y = y;

        // Сдвигаем все дочерние элементы вместе с панелью!
        for (AbstractWidget child : children) {
            child.setX(child.getX() + deltaX);
            child.setY(child.getY() + deltaY);
        }
    }

    // Добавляет кнопку или другой виджет ВНУТРЬ панели по ОТНОСИТЕЛЬНЫМ координатам.
    // X и Y относительно левого верхнего угла панели
    public <T extends AbstractWidget> T addChild(int relX, int relY, T widget) {
        widget.setX(this.x + relX);
        widget.setY(this.y + relY);

        this.children.add(widget);
        return widget;
    }

    // Рендер самой панели и ВСЕХ её детей
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // 1. Рисуем задний фон панели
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

        // 2. Рисуем все дочерние элементы (кнопки, тексты), привязанные к этой панели
        for (AbstractWidget child : children) {
            child.render(graphics, mouseX, mouseY, partialTick);
        }
    }

    // Передача кликов мыши дочерним элементам панели
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (GuiEventListener child : children) {
            if (child.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }

    // Геттеры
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
