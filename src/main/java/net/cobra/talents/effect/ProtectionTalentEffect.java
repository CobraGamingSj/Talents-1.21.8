package net.cobra.talents.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class ProtectionTalentEffect implements TalentEffect {
    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        if(user.isOnFire()) {
            user.setOnFire(false);
        }
    }
}
