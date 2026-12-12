package uz.fazik.soft;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class FazikClickGuiScreen extends Screen {
    public FazikClickGuiScreen() {
        super(Text.literal("FAZIK_SOFT — Boshqaruv Paneli"));
    }

    @Override
    protected void init() {
        List<String> keys = new ArrayList<>(FazikConfig.MODULES.keySet());
        int panelWidth = 360;
        int startX = (this.width - panelWidth) / 2;
        int startY = 48;

        for (int i = 0; i < keys.size(); i++) {
            String modName = keys.get(i);
            int col = i % 2;
            int row = i / 2;
            int x = startX + col * 184;
            int y = startY + row * 28;

            this.addDrawableChild(ButtonWidget.builder(getLabel(modName), btn -> {
                FazikConfig.toggle(modName);
                btn.setMessage(getLabel(modName));
            }).dimensions(x, y, 176, 22).build());
        }
    }

    private Text getLabel(String name) {
        boolean on = FazikConfig.isEnabled(name);
        return Text.literal(name + ": " + (on ? "YOQILGAN" : "O'CHIRILGAN"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xAA09090B);
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            "FAZIK_SOFT (" + FazikConfig.serverIp + " · Bansiz)",
            this.width / 2,
            20,
            0xFFFFFFFF
        );
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
