package net.cobra.talents.mixin;

import net.cobra.talents.util.PlayerEntityAccessor;
import net.cobra.talents.util.PlayerTalentData;
import net.cobra.talents.util.Talents;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BowItem.class)
public abstract class BowItemMixin {

    @Inject(method = "onStoppedUsing", at = @At("TAIL"))
    private void onBowReleased(ItemStack stack, World world, LivingEntity user, int remainingUseTicks, CallbackInfoReturnable<Boolean> cir) {
        if(!(user instanceof PlayerEntity player) || !(world instanceof ServerWorld serverWorld)) return;

        PlayerTalentData data = ((PlayerEntityAccessor)player).getTalentData();

        int multishotLevel = data.getTalentLevel(Talents.MULTISHOT.id());

        for(int i = 0; i < multishotLevel; i++) {
            PersistentProjectileEntity arrow = new ArrowEntity(EntityType.ARROW, world);
            arrow.setVelocity(player, player.getPitch(), player.getYaw() + (i - multishotLevel / 2F) * 5F, 0F, 3F, 1F);
        }
    }

}
