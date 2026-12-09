
package dev.vimerok.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import org.lwjgl.glfw.GLFW;

public class VimerokVisualsClient implements ClientModInitializer {

    public static final String MOD_ID = "vimerok_visuals";
    public static final String MOD_NAME = "Vimerok Visuals";

    private static KeyBinding clickGuiKey;

    @Override
    public void onInitializeClient() {

        // Load configurations
        ConfigManager.init();

        // Initialize modules
        ModuleManager.init();

        // Register HUD
        ModuleList.register();
        Watermark.register();

        // ClickGUI keybind
        clickGuiKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.vimerok_visuals.clickgui",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_RIGHT_SHIFT,
                        KeyBinding.Category.MISC
                )
        );

        // Open ClickGUI
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
        });

        // Register commands
        ClientCommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess) -> {
                    dispatcher.register(
                            ClientCommandManager.literal("vimerok")
                                    .executes(context -> {
                                        MinecraftClient client =
                                                MinecraftClient.getInstance();

                                        client.execute(() ->
                                                client.setScreen(
                                                        new ClickGuiScreen()
                                                )
                                        );

                                        return 1;
                                    })
                    );
                }
        );

        ConfigCommands.register();

        System.out.println(
                "[Vimerok] Visuals successfully loaded!"
        );
    }
}
