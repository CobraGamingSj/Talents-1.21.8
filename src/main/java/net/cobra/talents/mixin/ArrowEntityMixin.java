package net.cobra.talents.mixin;

import net.cobra.talents.util.PlayerEntityAccessor;
import net.cobra.talents.util.PlayerTalentData;
import net.cobra.talents.util.Talents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PersistentProjectileEntity.class)
public abstract class ArrowEntityMixin {

    @Inject(method = "onEntityHit", at = @At("TAIL"))
    public void entityCollision(EntityHitResult entityHitResult, CallbackInfo ci) {
        if(!(entityHitResult.getEntity() instanceof LivingEntity target)) return;
        PersistentProjectileEntity arrow = (PersistentProjectileEntity)(Object)this;

        if(!(arrow.getOwner() instanceof PlayerEntity player)) return;

        PlayerTalentData data = ((PlayerEntityAccessor)player).getTalentData();

        int criticalArrowLevel = data.getTalentLevel(Talents.CRITICAL_ARROW.id());
        if(criticalArrowLevel > 0 && player.getWorld() instanceof ServerWorld serverWorld) {
            Random random = player.getRandom();
            float chance = 0.1F * criticalArrowLevel;
            if(random.nextFloat() < chance) {
                float bonus = 5F * criticalArrowLevel;

                target.damage(serverWorld, player.getDamageSources().arrow(arrow, player), bonus);

                serverWorld.spawnParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 1, target.getZ(), 1000, 0.2, 0.2, 0.2, 0);
            }
        }

        int flameLevel = data.getTalentLevel(Talents.FLAME.id());
        if(flameLevel > 0) {
            target.setOnFireFor(2 * flameLevel);
        }

        int blowLevel = data.getTalentLevel(Talents.BLOW.id());
        if(blowLevel > 0 && target.getArmor() > 0 && player.getWorld() instanceof ServerWorld server) {
            float bonusDamage = target.getArmor() * 0.5F * blowLevel;

            target.damage(server, player.getDamageSources().arrow(arrow, player), bonusDamage);
        }
    }

}
