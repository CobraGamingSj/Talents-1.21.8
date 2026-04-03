package net.cobra.talents.client.gui.widget;

import net.cobra.talents.TalentsMod;
import net.cobra.talents.util.Talent;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class TalentButton extends ButtonWidget {
    private final Talent<?> talent;
    private final Identifier texture;

    public TalentButton(int x, int y, Talent<?> talent, PressAction onPress) {
        super(x, y, 16, 16, Text.empty(), onPress, DEFAULT_NARRATION_SUPPLIER);
        this.talent = talent;
        this.texture = Identifier.of(TalentsMod.MOD_ID, "textures/gui/talent_icon/" + talent.id().getPath() + ".png");
    }

    @Override
    protected void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {

        context.drawTexture(RenderPipelines.GUI_TEXTURED, texture, this.getX(), this.getY(), 0, 0, this.getWidth(), this.getHeight(), 16, 16);

        if(this.isHovered()) {
            setTooltip(Tooltip.of(Text.literal(talent.id().getPath().toUpperCase())));
            context.drawBorder(this.getX(), this.getY(), this.getWidth(), this.getHeight(), 0xFFFFFFFF);
        }
    }

}

