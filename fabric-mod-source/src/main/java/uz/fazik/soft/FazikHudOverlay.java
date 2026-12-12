package uz.fazik.soft;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.math.BlockPos;

public class FazikHudOverlay {
    public static void register() {
        HudRenderCallback.EVENT.register(FazikHudOverlay::onRender);
    }

    private static void onRender(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        TextRenderer tr = mc.textRenderer;
        int width = mc.getWindow().getScaledWidth();
        int height = mc.getWindow().getScaledHeight();

        // Top-Center FAZIK_SOFT Watermark (Staffs yo'q!)
        if (FazikConfig.isEnabled("FazikWatermark")) {
            String topText = "FAZIK_SOFT | " + mc.getCurrentFps() + " Fps | " + FazikConfig.serverIp;
            int textW = tr.getWidth(topText);
            int x = (width - textW) / 2;
            context.fill(x - 8, 6, x + textW + 8, 22, 0xCC141219);
            context.drawTextWithShadow(tr, topText, x, 10, 0xFFF4F4F5);
        }

        // Bottom-Left Biome & Coords
        if (FazikConfig.isEnabled("BiomeCoords")) {
            BlockPos pos = mc.player.getBlockPos();
            String coords = String.format("x %d  y %d  z %d", pos.getX(), pos.getY(), pos.getZ());
            int textW = tr.getWidth(coords);
            context.fill(8, height - 26, 20 + textW, height - 8, 0xCC141219);
            context.drawTextWithShadow(tr, coords, 14, height - 21, 0xFFE4E4E7);
        }

        // Top-Right Active Potions (Effektlar)
        if (FazikConfig.isEnabled("PotionHUD")) {
            int y = 10;
            for (StatusEffectInstance eff : mc.player.getStatusEffects()) {
                String label = eff.getEffectType().value().getName().getString() + " " + (eff.getDuration() / 20) + "s";
                int w = tr.getWidth(label);
                context.fill(width - w - 20, y - 3, width - 8, y + 11, 0xCC141219);
                context.drawTextWithShadow(tr, label, width - w - 14, y, 0xFFF4F4F5);
                y += 17;
            }
        }
    }
}
