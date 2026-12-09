
package dev.vimerok.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class ModuleList {

    private static final int PURPLE = 0xFFB99AFF;
    private static final int BACKGROUND = 0xAA211A30;
    private static final int WHITE = 0xFFFFFFFF;

    public static void register() {

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {

            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null || client.options.hudHidden) {
                return;
            }

            if (!ConfigManager.getBoolean("HUD.ModuleList", true)) {
                return;
            }

            render(drawContext, client);
        });
    }

    private static void render(
            DrawContext context,
            MinecraftClient client
    ) {

        int screenWidth = client.getWindow().getScaledWidth();

        int y = 8;
        int padding = 5;

        for (Module module : ModuleManager.getModules()) {

            if (!module.isEnabled()) {
                continue;
            }

            String name = module.getName();

            int textWidth = client.textRenderer.getWidth(name);
            int boxWidth = textWidth + padding * 2;

            int x = screenWidth - boxWidth - 8;

            context.fill(
                    x, y,
                    x + boxWidth, y + 15,
                    BACKGROUND
            );

            context.fill(
                    x, y,
                    x + 2, y + 15,
                    PURPLE
            );

            context.drawText(
                    client.textRenderer,
                    Text.literal(name),
                    x + padding,
                    y + 4,
                    WHITE,
                    false
            );

            y += 18;
        }
    }
}
