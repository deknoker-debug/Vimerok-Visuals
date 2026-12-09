package dev.vimerok.visuals;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public class ConfigCommands {

    public static void register() {

        ClientCommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess) -> {

                    dispatcher.register(
                            ClientCommandManager.literal("cfg")
                                    .then(ClientCommandManager.literal("save")
                                            .executes(context -> {
                                                ConfigManager.save();
                                                context.getSource().sendFeedback(
                                                        net.minecraft.text.Text.literal(
                                                                "Vimerok: Config saved!"
                                                        )
                                                );
                                                return 1;
                                            })
                                    )
                                    .then(ClientCommandManager.literal("reload")
                                            .executes(context -> {
                                                ConfigManager.init();
                                                context.getSource().sendFeedback(
                                                        net.minecraft.text.Text.literal(
                                                                "Vimerok: Config reloaded!"
                                                        )
                                                );
                                                return 1;
                                            })
                                    )
                    );
                }
        );
    }
}
