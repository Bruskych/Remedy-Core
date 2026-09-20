package org.bruskych.remedy_core.core;

import com.mojang.logging.LogUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(RemedyCore.MOD_ID)
public class RemedyCore {

    // Идентификатор мода-библиотеки
    public static final String MOD_ID = "remedy_core";

    // Логгер для вывода информации в консоль
    public static final Logger LOGGER = LogUtils.getLogger();

    public RemedyCore() {

        // Это слушатель событий этого мода
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext context = ModLoadingContext.get();

        // Этот объект - слушатель обычных событий
        MinecraftForge.EVENT_BUS.register(this);

        bus.addListener(this::commonSetup);

        context.registerConfig(ModConfig.Type.COMMON, RCConfig.COMMON_SPEC);
        context.registerConfig(ModConfig.Type.CLIENT, RCConfig.CLIENT_SPEC);
    }

    // Общая инициализация мода (клиент и сервер)
    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Remedy Core initialization complete.");
    }

    // Событие запуска сервера
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("The server starts up along with Remedy Core.");
    }

    // Клиентские события
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("The Remedy Core client component has been initialized.");
        }
    }
}