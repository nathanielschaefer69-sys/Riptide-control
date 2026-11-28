package com.example.riptidecontrol;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RiptideControl implements ModInitializer {
    public static final String MOD_ID = "riptide_control";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Riptide is disabled by default, including after a server restart.
    private static volatile boolean riptideEnabled = false;

    public static boolean isRiptideEnabled() {
        return riptideEnabled;
    }

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(CommandManager.literal("riptide")
                .requires(source -> source.hasPermissionLevel(2))
                .then(CommandManager.literal("allow")
                    .executes(context -> {
                        riptideEnabled = true;
                        context.getSource().sendFeedback(() -> Text.literal("Riptide has been ENABLED server-wide."), true);
                        return Command.SINGLE_SUCCESS;
                    }))
                .then(CommandManager.literal("deny")
                    .executes(context -> {
                        riptideEnabled = false;
                        context.getSource().sendFeedback(() -> Text.literal("Riptide has been DISABLED server-wide."), true);
                        return Command.SINGLE_SUCCESS;
                    }))
                .then(CommandManager.literal("status")
                    .executes(context -> {
                        String state = riptideEnabled ? "enabled" : "disabled";
                        context.getSource().sendFeedback(() -> Text.literal("Riptide is currently " + state + " server-wide."), false);
                        return Command.SINGLE_SUCCESS;
                    }))
            )
        );

        LOGGER.info("Riptide Control loaded. Riptide is disabled by default.");
    }
}
