package net.cobra.talents.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class FireSwordTalentEffect implements TalentEffect {

    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        if(target == null || level <= 0) return;
        if(!target.isFireImmune()) {
            float totalTicks = 0.5F * level;
            target.setOnFireFor(totalTicks);
        }
    }
}
