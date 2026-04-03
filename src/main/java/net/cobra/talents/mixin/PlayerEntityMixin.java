package net.cobra.talents.mixin;

import net.cobra.talents.event.TalentManager;
import net.cobra.talents.util.PlayerEntityAccessor;
import net.cobra.talents.util.PlayerTalentData;
import net.cobra.talents.util.Talents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin implements PlayerEntityAccessor {

    public final PlayerTalentData talentData = new PlayerTalentData();

    @ModifyArg(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity" +
            ";damage(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;F)Z"), index = 2)
    private float modifyDamage(float amount) {
        PlayerEntity player = (PlayerEntity)(Object)this;
        PlayerTalentData data = ((PlayerEntityAccessor)player).getTalentData();
        int level = data.getTalentLevel(Talents.PROTECTION.id());
        if(level > 0) {
            float reducedDamage = (0.01F * level) * 2;
            return amount * (1 - reducedDamage);
        }
        return amount;
    }

    @Inject(method = "writeCustomData", at = @At("HEAD"))
    private void saveTalentData(WriteView nbt, CallbackInfo ci) {
        talentData.talents$writeTalentData(nbt);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    public void increaseNaturalRegen(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity)(Object)this;
        if(!player.getWorld().isClient() && player.canFoodHeal() && player.getHungerManager().getSaturationLevel() > 0) {
            int healLvl = TalentManager.getTalentLevel(player, Talents.HEAL);
            if(healLvl > 0 && player.age % 80 == 0) {
                float healAmount = healLvl * 0.5F;
                player.heal(healAmount);
            }
        }
    }

    @Inject(method = "attack", at = @At("HEAD"))
    public void attack(Entity target, CallbackInfo ci) {
        if(target instanceof LivingEntity entity) {
            int level = TalentManager.getTalentLevel((PlayerEntity)(Object) this, Talents.ARMOR_PENETRATION);
            Talents.ARMOR_PENETRATION.effect().apply((PlayerEntity)(Object)this, entity, level);
        }
    }

    @Inject(method = "readCustomData", at = @At("HEAD"))
    private void loadTalentData(ReadView nbt, CallbackInfo ci) {
        talentData.talents$readTalentData(nbt);
    }

    @Override
    public PlayerTalentData getTalentData() {
        return this.talentData;
    }
}
