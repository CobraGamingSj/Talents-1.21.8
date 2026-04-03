package net.cobra.talents.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class ArmorPenetrationTalentEffect implements TalentEffect {
    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        if(level <= 0 || target == null) return;
        if(user.getWorld() instanceof ServerWorld serverWorld) {
            int armor = user.getArmor() * level;
            float extraDamage = armor * (0.5F * level);
            target.damage(serverWorld, user.getDamageSources().playerAttack(user), extraDamage);
        }
    }
}
