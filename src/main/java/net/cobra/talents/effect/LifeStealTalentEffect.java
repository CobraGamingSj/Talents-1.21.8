package net.cobra.talents.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class LifeStealTalentEffect implements TalentEffect{
    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        if(level <= 0) return;
        float healAmount = level * 0.25F;
        user.heal(healAmount);
    }
}
