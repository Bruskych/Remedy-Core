package org.bruskych.remedy_core.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class GuiRenderHelper {

    /**
     * Отрисовывает масштабируемый элемент интерфейса (окно, кнопку или панель) по технологии Nine-Patch (Nine-Slice).
     * Метод разрезает исходную текстуру на 9 сегментов (4 неискажаемых угла, 4 растягиваемых края и центральную часть),
     * что позволяет динамически изменять ширину и высоту элемента без визуальной деформации его границ.
     */
    public static void renderNineSlice(
            GuiGraphics graphics,     // Контекст рендеринга Minecraft
            ResourceLocation texture, // Путь к PNG файлу текстуры
            int x,                    // X координата верхнего левого угла на экране
            int y,                    // Y координата верхнего левого угла на экране
            int width,                // Итоговая ширина всей панели
            int height,               // Итоговая высота всей панели
            int u,                    // Начальный X (U) на самой текстуре PNG
            int v,                    // Начальный Y (V) на самой текстуре PNG
            int cornerLength,         // Размер нерастягиваемого угла (в пикселях)
            int centerLength          // Размер центральной части на PNG до растяжения
    ) {
        int cor = cornerLength;
        int cen = centerLength;
        int corcen = cor + cen;

        int innerWidth = width - cornerLength * 2;
        int innerHeight = height - cornerLength * 2;

        int coriw = cor + innerWidth;
        int corih = cor + innerHeight;

        // Top-Left: Левый верхний угол (фиксированный размер, не деформируется)
        graphics.blit(
                texture,
                x,
                y,
                cor,
                cor,
                u,
                v,
                cor,
                cor,
                256,
                256
        );

        // Top: Верхняя граница (масштабируется по ширине панели)
        graphics.blit(
                texture,
                x + cor,
                y,
                innerWidth,
                cor,
                u + cor,
                v,
                cen,
                cor,
                256,
                256
        );

        // Top-Right: Правый верхний угол (фиксированный размер, не деформируется)
        graphics.blit(
                texture,
                x + coriw,
                y,
                cor,
                cor,
                u + corcen,
                v,
                cor,
                cor,
                256,
                256
        );

        // Left: Левая граница (масштабируется по высоте панели)
        graphics.blit(
                texture,
                x,
                y + cor,
                cor,
                innerHeight,
                u,
                v + cor,
                cor,
                cen,
                256,
                256
        );

        // Center: Центральная область (заполняет всё внутреннее пространство панели)
        graphics.blit(
                texture,
                x + cor,
                y + cor,
                innerWidth,
                innerHeight,
                u + cor,
                v + cor,
                cen,
                cen,
                256,
                256
        );

        // Right: Правая граница (масштабируется по высоте панели)
        graphics.blit(
                texture,
                x + coriw,
                y + cor,
                cor,
                innerHeight,
                u + corcen,
                v + cor,
                cor,
                cen,
                256,
                256
        );

        // Bottom-Left: Левый нижний угол (фиксированный размер, не деформируется)
        graphics.blit(
                texture,
                x,
                y + corih,
                cor,
                cor,
                u,
                v + corcen,
                cor,
                cor,
                256,
                256
        );

        // Bottom: Нижняя граница (масштабируется по ширине панели)
        graphics.blit(
                texture,
                x + cor,
                y + corih,
                innerWidth,
                cor,
                u + cor,
                v + corcen,
                cen,
                cor,
                256,
                256
        );

        // Bottom-Right: Правый нижний угол (фиксированный размер, не деформируется)
        graphics.blit(
                texture,
                x + coriw,
                y + corih,
                cor,
                cor,
                u + corcen,
                v + corcen,
                cor,
                cor,
                256,
                256
        );
    }
}