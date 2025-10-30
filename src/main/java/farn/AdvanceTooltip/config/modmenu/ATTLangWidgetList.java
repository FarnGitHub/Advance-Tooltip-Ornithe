package farn.AdvanceTooltip.config.modmenu;

import com.mojang.blaze3d.vertex.BufferBuilder;
import farn.AdvanceTooltip.AdvanceToolTipPlus;
import farn.AdvanceTooltip.config.ATTLangOption;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ListWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;

import java.util.ArrayList;
import java.util.List;

public class ATTLangWidgetList extends ListWidget {
    private final Screen selfScreen;
    public TextFieldWidget currentTextField;
    public List<TextFieldWidgetDynamic> textBox = new ArrayList<>();

    public ATTLangWidgetList(Screen screen) {
        super(AdvanceToolTipPlus.mc, screen.width, screen.height, 32, screen.height - 55 + 4, 36);
        selfScreen = screen;
        for(ATTLangOption lang: ATTLangOption.values()) {
            textBox.add(new TextFieldWidgetDynamic(selfScreen, AdvanceToolTipPlus.mc.textRenderer, 0, 0, 200, 15, lang.getLang()));
        }
        this.setRenderSelectionHighlight(false);
    }

    protected int size() {
        return ATTLangOption.values().length;
    }

    protected void entryClicked(int i, boolean bl) {
        currentTextField = textBox.get(i);
    }

    protected boolean isEntrySelected(int index) {
        return textBox.get(index) == currentTextField;
    }

    protected int getHeight() {
        return this.size() * 36;
    }

    protected void renderBackground() {
    }

    protected void renderEntry(int i, int j, int k, int l, BufferBuilder tesselator) {
        String optionsName = ATTLangOption.values()[i].langName;
        selfScreen.drawString(AdvanceToolTipPlus.mc.textRenderer, optionsName, j + 4, k + 1, 16777215);
        TextFieldWidgetDynamic singleTextBox = textBox.get(i);
        singleTextBox.renderWithDynamicPosition(j + 2, k + 12);
        singleTextBox.setFocused(isEntrySelected(i));
    }

}
