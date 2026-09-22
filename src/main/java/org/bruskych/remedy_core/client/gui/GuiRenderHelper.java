package org.bruskych.remedy_core.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

/**
 * Отрисовывает масштабируемый элемент интерфейса (окно или панель) по технологии 9-Slice.
 * Метод делит картинку на 9 частей и рисует их по отдельности:
 * - 4 угла остаются фиксированного размера и не искажаются при изменении масштаба.
 * - 4 стороны (края) растягиваются только в одном направлении (по горизонтали или вертикали).
 * - Центр растягивается во все стороны, заполняя оставшееся пространство.
 */
public class GuiRenderHelper {

    /**
     * Отрисовывает масштабируемый элемент интерфейса по технологии Nine-Slice (Nine-Patch).
     *
     * @param graphics       Контекст рендеринга Minecraft
     * @param texture        Путь к PNG файлу текстуры
     * @param x              X координата верхнего левого угла на экране
     * @param y              Y координата верхнего левого угла на экране
     * @param width          Итоговая ширина всей панели
     * @param height         Итоговая высота всей панели
     * @param u              Начальный X (U) на самой текстуре PNG
     * @param v              Начальный Y (V) на самой текстуре PNG
     * @param cornerLength   Размер неизменяемого угла (в пикселях)
     * @param centerLength   Размер центральной части на PNG до растяжения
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
        // Сумма размера угла и центральной части на текстуре (используется для перехода к правому/нижнему краю текстуры)
        int cornerAndCenter = cornerLength + centerLength;

        // Ширина и высота внутренней растягиваемой зоны (общая ширина/высота минус два угла)
        int innerWidth = width - cornerLength * 2;
        int innerHeight = height - cornerLength * 2;

        // Абсолютная позиция правого/нижнего края экрана до начала правого/нижнего угла
        int cornerPlusInnerWidth = cornerLength + innerWidth;
        int cornerPlusInnerHeight = cornerLength + innerHeight;

        // Top-Left: Левый верхний угол (фиксированный размер, не деформируется)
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

        // Top: Верхняя граница (масштабируется по ширине панели)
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

        // Top-Right: Правый верхний угол (фиксированный размер, не деформируется)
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

        // Left: Левая граница (масштабируется по высоте панели)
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

        // Center: Центральная область (заполняет всё внутреннее пространство панели)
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

        // Right: Правая граница (масштабируется по высоте панели)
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

        // Bottom-Left: Левый нижний угол (фиксированный размер, не деформируется)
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

        // Bottom: Нижняя граница (масштабируется по ширине панели)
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

        // Bottom-Right: Правый нижний угол (фиксированный размер, не деформируется)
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
}