package net.cobra.talents.mixin;

import net.cobra.talents.util.ModTags;
import net.cobra.talents.util.PlayerEntityAccessor;
import net.cobra.talents.util.PlayerTalentData;
import net.cobra.talents.util.Talents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Unique
    private ItemStack talents$originalStack = null;
    @Unique
    private boolean talents$temporaryShieldStack = false;

    @ModifyVariable(method = "addStatusEffect(Lnet/minecraft/entity/effect/StatusEffectInstance;)Z", at = @At("HEAD"), index = 1, argsOnly = true)
    private StatusEffectInstance addEffect(StatusEffectInstance effect) {
        if (!((Object) this instanceof PlayerEntity player)) {
            return effect;
        }

        PlayerTalentData data = ((PlayerEntityAccessor)player).getTalentData();
        RegistryEntry<StatusEffect> entry = Registries.STATUS_EFFECT.getEntry(effect.getEffectType().value());
        if(!entry.isIn(ModTags.HARMFUL_EFFECTS)) {
            return effect;
        }
        int level = data.getTalentLevel(Talents.RESILIENCE.id());
        int newDur = Math.max(20, (int)(effect.getDuration() * (1 - 0.1 * level)));
        int newAmplifier = Math.max(0, effect.getAmplifier() - level /3);

        return new StatusEffectInstance(effect.getEffectType(), newDur, newAmplifier, effect.isAmbient(), effect.shouldShowParticles(), effect.shouldShowIcon());
    }

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void talents$applyShieldEffect(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {

        LivingEntity living = (LivingEntity)(Object)this;

        if(living instanceof PlayerEntity player) {

            PlayerTalentData data = ((PlayerEntityAccessor)player).getTalentData();
            int level = data.getTalentLevel(Talents.SHIELD.id());
            if(level <= 0) return;
            long time = world.getTime();
            if(!data.canActivateShield(time, 100 * (11 - level))) return;

            if(!(player.getOffHandStack().getItem() instanceof ShieldItem) || player.getOffHandStack().getItem() instanceof ShieldItem){
                talents$originalStack = player.getOffHandStack().copy();
                talents$temporaryShieldStack = true;
                player.equipStack(EquipmentSlot.OFFHAND, new ItemStack(Items.SHIELD));
                player.setCurrentHand(Hand.OFF_HAND);
                player.setSneaking(true);
            }

            data.updateCooldown(time);
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "damage", at= @At("TAIL"))
    private void talents$damage(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity living = (LivingEntity)(Object)this;
        if(!(living instanceof PlayerEntity player)) return;

        if(talents$temporaryShieldStack && talents$originalStack != null) {
            player.equipStack(EquipmentSlot.OFFHAND, talents$originalStack);
            talents$originalStack = null;
            talents$temporaryShieldStack = false;
            player.setSneaking(false);
        }

        if(!(source.getAttacker() instanceof LivingEntity attacker)) return;
        PlayerTalentData data = ((PlayerEntityAccessor)player).getTalentData();
        int level = data.getTalentLevel(Talents.THORNS.id());
        if(level <= 0) return;

        float thornsDamage = 1F * level;

        attacker.damage(world, player.getDamageSources().thorns(player), thornsDamage);
    }

}
