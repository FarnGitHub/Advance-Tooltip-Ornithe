package farn.AdvanceTooltip.config.modmenu;

import farn.AdvanceTooltip.config.ATTConfig;
import farn.AdvanceTooltip.config.ATTLangOption;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.OptionButtonWidget;

public class ATTOptionsScreen extends Screen {
    private final Screen parent;

    public ATTOptionsScreen(Screen parentScreen) {
        parent = parentScreen;
    }

    @Override
    public void init() {
        this.buttons.clear();
        this.buttons.add(new ButtonWidget(1, this.width / 2 - 100, this.height / 4 + 24, modernTip()));
        this.buttons.add(new ButtonWidget(2, this.width / 2 - 100, this.height / 4 + 48, durabPercent()));
        this.buttons.add(new ButtonWidget(3, this.width / 2 - 100, this.height / 4 + 72, DebugItem()));
        this.buttons.get(2).visible = false;
        this.buttons.add(new ButtonWidget(4, this.width / 2 - 100, this.height / 4 + 110, "Lang Options"));
        this.buttons.add(new OptionButtonWidget(100, this.width / 2 - 75, this.height - 48, "Done"));
    }

    protected void buttonClicked(ButtonWidget button) {
        if(!button.active) return;

        switch(button.id) {
            case 1:
                ATTConfig.modernStyle = !ATTConfig.modernStyle;
                updateOptions(button, modernTip());
                break;
            case 2:
                ATTConfig.durabilityAsPercentage = !ATTConfig.durabilityAsPercentage;
                updateOptions(button, durabPercent());
                break;
            case 3:
                ATTConfig.giveDebugItem = !ATTConfig.giveDebugItem;
                updateOptions(button, DebugItem());
                break;
            case 4:
                this.minecraft.openScreen(new LangChangerScreen(this));
                break;
            case 100:
                ATTConfig.saveOrCreateOptionFile();
                this.minecraft.openScreen(parent);
        }

    }

    public void render(int mouseX, int mouseY, float tickDelta) {
        this.renderBackground();
        super.render(mouseX, mouseY, tickDelta);
        this.drawCenteredString(this.textRenderer, "Advance Tooltip Configuration", this.width / 2, 16, 16777215);
    }

    private String durabPercent() {
        return "Percentage Based Durability: " + (ATTConfig.durabilityAsPercentage ? "ON" : "OFF");
    }

    private String modernTip() {
        return "Modern Tooltip: " + (ATTConfig.modernStyle ? "ON" : "OFF");
    }

    private String DebugItem() {
        return "Debug Item: " + (ATTConfig.giveDebugItem ? "ON" : "OFF");
    }

    private void updateOptions(ButtonWidget button, String string) {
        button.message = string;
        ATTConfig.saveOrCreateOptionFile();
    }

    /*protected void renderDarkOverlay() {
        int minX = 0;
        int maxX = this.width;
        int minY = 32;
        int maxY = this.height - 55 + 4;
        BufferBuilder bufferBuilder = BufferBuilder.INSTANCE;
        if(this.minecraft.world != null) {
            this.fillGradient(0, 0, this.width, this.height, -1072689136, -804253680);
        } else {
            GL11.glDisable(2896);
            GL11.glDisable(2912);
            GL11.glBindTexture(3553, this.minecraft.textureManager.load("/gui/background.png"));
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            float f = 32.0F;
            bufferBuilder.start();
            bufferBuilder.color(2105376);
            bufferBuilder.vertex((double)minX, (double)maxY, 0.0, (double)((float)minX / f), (double)((float)(maxY) / f));
            bufferBuilder.vertex((double)maxX, (double)maxY, 0.0, (double)((float)maxX / f), (double)((float)(maxY) / f));
            bufferBuilder.vertex((double)maxX, (double)minY, 0.0, (double)((float)maxX / f), (double)((float)(minY) / f));
            bufferBuilder.vertex((double)minX, (double)minY, 0.0, (double)((float)minX / f), (double)((float)(minY) / f));
            bufferBuilder.end();
        }
        int var21 = 4;
        this.renderHoleBackground(0, minY, 255, 255);
        this.renderHoleBackground(maxY, this.height, 255, 255);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3008);
        GL11.glShadeModel(7425);
        GL11.glDisable(3553);
        bufferBuilder.start();
        bufferBuilder.color(0, 0);
        bufferBuilder.vertex((double)minX, (double)(minY + var21), 0.0, 0.0, 1.0);
        bufferBuilder.vertex((double)maxX, (double)(minY + var21), 0.0, 1.0, 1.0);
        bufferBuilder.color(0, 255);
        bufferBuilder.vertex((double)maxX, (double)minY, 0.0, 1.0, 0.0);
        bufferBuilder.vertex((double)minX, (double)minY, 0.0, 0.0, 0.0);
        bufferBuilder.end();
        bufferBuilder.start();
        bufferBuilder.color(0, 255);
        bufferBuilder.vertex((double)minX, (double)maxY, 0.0, 0.0, 1.0);
        bufferBuilder.vertex((double)maxX, (double)maxY, 0.0, 1.0, 1.0);
        bufferBuilder.color(0, 0);
        bufferBuilder.vertex((double)maxX, (double)(maxY - var21), 0.0, 1.0, 0.0);
        bufferBuilder.vertex((double)minX, (double)(maxY - var21), 0.0, 0.0, 0.0);
        bufferBuilder.end();

        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glShadeModel(GL11.GL_FLAT);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderHoleBackground(int top, int bottom, int topAlpha, int bottomAlpha) {
        BufferBuilder bufferBuilder = BufferBuilder.INSTANCE;
        GL11.glBindTexture(3553, this.minecraft.textureManager.load("/gui/background.png"));
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        float f = 32.0F;
        bufferBuilder.start();
        bufferBuilder.color(4210752, bottomAlpha);
        bufferBuilder.vertex(0.0, (double)bottom, 0.0, 0.0, (double)((float)bottom / f));
        bufferBuilder.vertex((double)this.width, (double)bottom, 0.0, (double)((float)this.width / f), (double)((float)bottom / f));
        bufferBuilder.color(4210752, topAlpha);
        bufferBuilder.vertex((double)this.width, (double)top, 0.0, (double)((float)this.width / f), (double)((float)top / f));
        bufferBuilder.vertex(0.0, (double)top, 0.0, 0.0, (double)((float)top / f));
        bufferBuilder.end();
    }*/

}
