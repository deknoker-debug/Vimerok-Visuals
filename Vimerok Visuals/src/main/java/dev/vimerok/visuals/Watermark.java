
package dev.vimerok.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class Watermark {

    private static final int PURPLE = 0xFFB99AFF;
    private static final int BACKGROUND = 0xCC211A30;
    private static final int WHITE = 0xFFFFFFFF;

    public static void register() {

        HudRenderCallback.EVENT.register((context, tickCounter) -> {

            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null || client.options.hudHidden) {
                return;
            }

            if (!ConfigManager.getBoolean("HUD.Watermark", true)) {
                return;
            }

            render(context, client);
        });
    }

    private static void render(
            DrawContext context,
            MinecraftClient client
    ) {

        String title = "Vimerok";
        String subtitle = "Visuals";

        int x = 8;
        int y = 8;

        int titleWidth = client.textRenderer.getWidth(title);
        int subtitleWidth = client.textRenderer.getWidth(subtitle);

        int width = titleWidth + subtitleWidth + 25;
        int height = 22;

        // Background
        context.fill(
                x, y,
                x + width, y + height,
                BACKGROUND
        );

        // Purple accent
        context.fill(
                x, y,
                x + 3, y + height,
                PURPLE
        );

        // Client name
        context.drawText(
                client.textRenderer,
                Text.literal(title),
                x + 9,
                y + 7,
                WHITE,
                false
        );

        // Subtitle
        context.drawText(
                client.textRenderer,
                Text.literal(subtitle),
                x + 12 + titleWidth,
                y + 7,
                PURPLE,
                false
        );
    }
}
