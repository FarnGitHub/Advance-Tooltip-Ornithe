package farn.AdvanceTooltip.config.modmenu;

import farn.AdvanceTooltip.mixin.TextFieldWidgetAccessor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.render.TextRenderer;

public class TextFieldWidgetDynamic extends TextFieldWidget {
    private TextFieldWidgetAccessor accessor;

    public TextFieldWidgetDynamic(Screen screen, TextRenderer textRenderer, int i, int j, int k, int l, String string) {
        super(screen, textRenderer, i, j, k, l, string);
        accessor = (TextFieldWidgetAccessor) this;
    }

    public void renderWithDynamicPosition(int x, int y) {
        accessor.setX(x);
        accessor.setY(y);
        super.render();
    }

}
