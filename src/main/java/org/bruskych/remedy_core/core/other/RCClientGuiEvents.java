package org.bruskych.remedy_core.core.other;

import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Handles client-side GUI events.
 * Removes focus from buttons and sliders after interaction with them
 * to prevent them from remaining visually highlighted after a click.
 */
@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class RCClientGuiEvents {

    // Handles mouse press events to clear focus from clicked buttons
    @SubscribeEvent
    public static void onMouseClicked(ScreenEvent.MouseButtonPressed.Post event) {
        GuiEventListener focused = getFocusedWidget(event.getScreen());

        if (focused instanceof AbstractButton) {
            focused.setFocused(false);
        }
    }

    // Handles mouse release events to clear focus from sliders after dragging/adjusting
    @SubscribeEvent
    public static void onMouseReleased(ScreenEvent.MouseButtonReleased.Post event) {
        GuiEventListener focused = getFocusedWidget(event.getScreen());

        if (focused instanceof AbstractSliderButton) {
            focused.setFocused(false);
        }
    }

    // Retrieves the currently focused widget from the screen component path
    private static GuiEventListener getFocusedWidget(Screen screen) {
        ComponentPath path = screen.getCurrentFocusPath();
        if (path == null) {
            return null;
        }
        while (path instanceof ComponentPath.Path p) {
            path = p.childPath();
        }
        return path.component();
    }
}
