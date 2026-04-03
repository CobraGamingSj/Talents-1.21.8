package net.cobra.talents.client.gui.screen;

import net.cobra.talents.TalentsMod;
import net.cobra.talents.client.gui.widget.TalentButton;
import net.cobra.talents.networking.TalentDataPayload;
import net.cobra.talents.util.Talent;
import net.cobra.talents.util.Talents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class TalentScreen extends Screen {
    private static final Identifier TALENTS = Identifier.of(TalentsMod.MOD_ID, "textures/gui/window/talent.png");
    private static final Text TALENTS_TEXT = Text.translatable("gui.talents");
    private final PlayerEntity player;
    private final Map<Talent, ButtonWidget> talentButtons = new HashMap<>();
    private Talent selectedTalent;
    private ButtonWidget unlockButton;

    protected TalentScreen(PlayerEntity player) {
        super(TALENTS_TEXT);
        this.player = player;
    }

    public PlayerEntity getPlayer() {
        return player;
    }

    @Override
    protected void init() {

        int i = (this.width - 176) / 2;
        int j = (this.height - 166) / 2;

        TalentButton attackTalentButton = new TalentButton(i + 10, j + 30, Talents.ATTACK, button -> onTalentSelected(Talents.ATTACK));
        this.addDrawableChild(attackTalentButton);
        talentButtons.put(Talents.ATTACK, attackTalentButton);

        TalentButton fireSwordTalentButton = new TalentButton(i + 42, j + 20, Talents.FIRE_SWORD, button -> onTalentSelected(Talents.FIRE_SWORD));
        this.addDrawableChild(fireSwordTalentButton);
        talentButtons.put(Talents.FIRE_SWORD, fireSwordTalentButton);

        TalentButton sharpSwordTalentButton = new TalentButton(i + 68, j + 20, Talents.QUICK_HIT, button -> onTalentSelected(Talents.QUICK_HIT));
        this.addDrawableChild(sharpSwordTalentButton);
        talentButtons.put(Talents.QUICK_HIT, sharpSwordTalentButton);

        TalentButton armorPenetrationTalentButton = new TalentButton(i + 94, j + 20, Talents.ARMOR_PENETRATION, button -> onTalentSelected(Talents.ARMOR_PENETRATION));
        this.addDrawableChild(armorPenetrationTalentButton);
        talentButtons.put(Talents.ARMOR_PENETRATION, armorPenetrationTalentButton);

        TalentButton thunderTalentButton = new TalentButton(i + 120, j + 20, Talents.THUNDER, button -> onTalentSelected(Talents.THUNDER));
        this.addDrawableChild(thunderTalentButton);
        talentButtons.put(Talents.THUNDER, thunderTalentButton);

        TalentButton blowTalentButton = new TalentButton(i + 42, j + 40, Talents.BLOW, button -> onTalentSelected(Talents.BLOW));
        this.addDrawableChild(blowTalentButton);
        talentButtons.put(Talents.BLOW, blowTalentButton);

        TalentButton critTalentButton = new TalentButton(i + 68, j + 40, Talents.CRITICAL_ARROW,button -> onTalentSelected(Talents.CRITICAL_ARROW));
        this.addDrawableChild(critTalentButton);
        talentButtons.put(Talents.CRITICAL_ARROW, critTalentButton);

        TalentButton multishotTalentButton = new TalentButton(i + 94, j + 40, Talents.MULTISHOT, button -> onTalentSelected(Talents.MULTISHOT));
        this.addDrawableChild(multishotTalentButton);
        talentButtons.put(Talents.MULTISHOT, multishotTalentButton);

        TalentButton flameTalentButton = new TalentButton(i + 120, j + 40, Talents.FLAME, button -> onTalentSelected(Talents.FLAME));
        this.addDrawableChild(flameTalentButton);
        talentButtons.put(Talents.FLAME, flameTalentButton);

        TalentButton lifestealTalentButton = new TalentButton(i + 150, j + 30, Talents.LIFE_STEAL, button -> onTalentSelected(Talents.LIFE_STEAL));
        this.addDrawableChild(lifestealTalentButton);
        talentButtons.put(Talents.LIFE_STEAL, lifestealTalentButton);

        TalentButton armorTalentButton = new TalentButton(i + 10, j + 74, Talents.ARMOR, button -> onTalentSelected(Talents.ARMOR));
        this.addDrawableChild(armorTalentButton);
        talentButtons.put(Talents.ARMOR, armorTalentButton);

        TalentButton firmTalentButton = new TalentButton(i + 42, j + 64, Talents.FIRM, button -> onTalentSelected(Talents.FIRM));
        this.addDrawableChild(firmTalentButton);
        talentButtons.put(Talents.FIRM, firmTalentButton);

        TalentButton toughTalentButton = new TalentButton(i + 68, j + 64, Talents.TOUGH, button -> onTalentSelected(Talents.TOUGH));
        this.addDrawableChild(toughTalentButton);
        talentButtons.put(Talents.TOUGH, toughTalentButton);

        TalentButton healthBoostTalentButton = new TalentButton(i + 94, j + 64, Talents.HEALTH_BOOST, button -> onTalentSelected(Talents.HEALTH_BOOST));
        this.addDrawableChild(healthBoostTalentButton);
        talentButtons.put(Talents.HEALTH_BOOST, healthBoostTalentButton);

        TalentButton healTalentButton = new TalentButton(i + 120, j + 64, Talents.HEAL, button -> onTalentSelected(Talents.HEAL));
        this.addDrawableChild(healTalentButton);
        talentButtons.put(Talents.HEAL, healTalentButton);

        TalentButton freeFallTalentButton = new TalentButton(i + 42, j + 84, Talents.FEATHER_FALL, button -> onTalentSelected(Talents.FEATHER_FALL));
        this.addDrawableChild(freeFallTalentButton);
        talentButtons.put(Talents.FEATHER_FALL, freeFallTalentButton);

        TalentButton fireProtTalentButton = new TalentButton(i + 68, j + 84, Talents.PROTECTION, button -> onTalentSelected(Talents.PROTECTION));
        this.addDrawableChild(fireProtTalentButton);
        talentButtons.put(Talents.PROTECTION, fireProtTalentButton);

        TalentButton blastProtTalentButton = new TalentButton(i + 94, j + 84, Talents.SHIELD, button -> onTalentSelected(Talents.SHIELD));
        this.addDrawableChild(blastProtTalentButton);
        talentButtons.put(Talents.SHIELD, blastProtTalentButton);

        TalentButton thornsTalentButton = new TalentButton(i + 120, j + 84, Talents.THORNS, button -> onTalentSelected(Talents.THORNS));
        this.addDrawableChild(thornsTalentButton);
        talentButtons.put(Talents.THORNS, thornsTalentButton);

        TalentButton resilienceTalentButton = new TalentButton(i + 150, j + 74, Talents.RESILIENCE, button -> onTalentSelected(Talents.RESILIENCE));
        this.addDrawableChild(resilienceTalentButton);
        talentButtons.put(Talents.RESILIENCE, resilienceTalentButton);

        unlockButton = ButtonWidget.builder(Text.translatable("talents.unlock"), button -> {
            if(selectedTalent != null) {
                ClientPlayNetworking.send(new TalentDataPayload(selectedTalent.buttonIndex()));
            }
        }).dimensions(i + 60, j + 125, 60, 20).build();

        this.addDrawableChild(unlockButton);
        unlockButton.visible = false;
    }

    private void onTalentSelected(Talent talent) {
        selectedTalent = talent;
        unlockButton.setTooltip(Tooltip.of(Text.literal("Unlock talent: " + talent.id().getPath())));
        unlockButton.visible = true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (TalentKeyBinding.TALENT_SCREEN_KEY.matchesKey(keyCode, scanCode)) {
            assert this.client != null;
            this.client.setScreen(null);
            this.client.mouse.lockCursor();
            return true;
        } else {
            return super.keyPressed(keyCode, scanCode, modifiers);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int x = (this.width - 176) / 2;
        int y = (this.height - 166) / 2;

        context.drawTexture(RenderPipelines.GUI_TEXTURED, TALENTS, x, y, 0.0F, 0.0F, 176, 166, 256, 256);
        super.render(context, mouseX, mouseY, delta);
        context.drawText(this.textRenderer, TALENTS_TEXT, x + 10, y + 8, 4210752, false);
    }
}
