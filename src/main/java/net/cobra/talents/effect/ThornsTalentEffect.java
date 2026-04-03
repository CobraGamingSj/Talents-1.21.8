package net.cobra.talents.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class ThornsTalentEffect implements TalentEffect {
    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        if(target == null || level <= 0) return;
        if(user.getWorld() instanceof ServerWorld world) {
            float reflectedDamage = 1F * level;

            target.damage(world, user.getDamageSources().thorns(user), reflectedDamage);
            user.getWorld().sendEntityStatus(user, (byte)33);
        }

    }
}
