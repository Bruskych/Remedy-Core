package org.bruskych.remedy_core.core;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.BooleanValue;
import org.apache.commons.lang3.tuple.Pair;

public class RCConfig {

    // Common mod settings (server + client)
    // TODO: Автопрыжок + Анимация блоков + DELETE CLIENT CONFIG
    public static class Common {

        public final BooleanValue enableDebugLogging;
        public Common(ForgeConfigSpec.Builder builder) {
            builder.push("general");

            enableDebugLogging = builder
                    .comment("Enable Remedy Core debug message output to the console log.")
                    .define("enableDebugLogging", false);

            builder.pop();
        }
    }

    // Client-side settings (interfaces, visuals)
    public static class Client {

        public final BooleanValue enableGuiAnimations;
        public Client(ForgeConfigSpec.Builder builder) {
            builder.push("gui");

            enableGuiAnimations = builder
                    .comment("Enable smooth animations for custom Remedy Core interfaces")
                    .define("enableGuiAnimations", true);

            builder.pop();
        }
    }

    // Configuration specifications and instances
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    public static final ForgeConfigSpec CLIENT_SPEC;
    public static final Client CLIENT;

    static {
        Pair<Common, ForgeConfigSpec> commonSpecPair = new ForgeConfigSpec.Builder().configure(Common::new);
        COMMON_SPEC = commonSpecPair.getRight();
        COMMON = commonSpecPair.getLeft();

        Pair<Client, ForgeConfigSpec> clientSpecPair = new ForgeConfigSpec.Builder().configure(Client::new);
        CLIENT_SPEC = clientSpecPair.getRight();
        CLIENT = clientSpecPair.getLeft();
    }
}