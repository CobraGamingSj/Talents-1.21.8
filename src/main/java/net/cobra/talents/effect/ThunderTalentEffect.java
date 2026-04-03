package net.cobra.talents.effect;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class ThunderTalentEffect implements TalentEffect {
    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        ServerWorld world = (ServerWorld) user.getWorld();
        if(world == null || target == null || level <= 0) return;

        EntityType.LIGHTNING_BOLT.spawn(world, target.getBlockPos().add(1, 1, 1), SpawnReason.TRIGGERED);
        EntityType.LIGHTNING_BOLT.spawn(world, target.getBlockPos().add(1, -1, 1), SpawnReason.TRIGGERED);
        EntityType.LIGHTNING_BOLT.spawn(world, target.getBlockPos().add(1, -1, 1), SpawnReason.TRIGGERED);
        EntityType.LIGHTNING_BOLT.spawn(world, target.getBlockPos().add(1, 1, 1), SpawnReason.TRIGGERED);
    }
}
