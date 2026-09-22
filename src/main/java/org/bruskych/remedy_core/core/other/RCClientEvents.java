package org.bruskych.remedy_core.core.other;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.bruskych.remedy_core.core.RemedyCore;

import java.util.ArrayList;
import java.util.List;

/**
 * Клиентский менеджер событий
 */
@Mod.EventBusSubscriber(modid = RemedyCore.MOD_ID, value = Dist.CLIENT)
public class RCClientEvents {

    private static final List<Runnable> LOGIN_ACTIONS = new ArrayList<>();
    private static boolean pendingLoginActions = false;

    /*
    Вход в мир.
    Устанавливаем флаг, что игрок заходит в мир
    */
    @SubscribeEvent
    public static void onLoggingIn(ClientPlayerNetworkEvent.LoggingIn event) {
        pendingLoginActions = true;
    }

    /*
    Выход из мира.
    Сбрасываем флаг при выходе из мира
    */
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        pendingLoginActions = false;
    }

    /*
    Открыть экран расы.
    Отслеживает момент готовности и выполняет действия
    */
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (pendingLoginActions && event.phase == TickEvent.Phase.END) {
            Minecraft mc = Minecraft.getInstance();

            if (mc.player != null && mc.level != null && mc.screen == null) {
                pendingLoginActions = false;

                mc.execute(() -> {
                    for (Runnable action : LOGIN_ACTIONS) {
                        action.run();
                    }
                });
            }
        }
    }

    /*
    Регистрирует действие
    */
    public static void addLoginAction(Runnable action) {
        LOGIN_ACTIONS.add(action);
    }
}