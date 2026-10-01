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
 * Client-side event manager.
 */
@Mod.EventBusSubscriber(modid = RemedyCore.MOD_ID, value = Dist.CLIENT)
public class RCClientEvents {

    private static final List<Runnable> LOGIN_ACTIONS = new ArrayList<>();
    private static boolean pendingLoginActions = false;

    // Player logging in.
    // Sets the flag indicating the player is entering the world.
    @SubscribeEvent
    public static void onLoggingIn(ClientPlayerNetworkEvent.LoggingIn event) {
        pendingLoginActions = true;
    }

    // Player logging out.
    // Resets the flag upon leaving the world.
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        pendingLoginActions = false;
    }

    // Client tick handler.
    // Monitors readiness and executes queued login actions.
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

    // Registers a deferred action to run on player login.
    public static void addLoginAction(Runnable action) {
        LOGIN_ACTIONS.add(action);
    }
}