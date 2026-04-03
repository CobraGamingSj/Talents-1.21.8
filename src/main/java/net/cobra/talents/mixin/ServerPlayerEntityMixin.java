package net.cobra.talents.mixin;

import net.cobra.talents.event.TalentManager;
import net.cobra.talents.util.PlayerEntityAccessor;
import net.cobra.talents.util.PlayerTalentData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin implements PlayerEntityAccessor {

    @Unique
    private final PlayerTalentData talentData = new PlayerTalentData();

    @Override
    public PlayerTalentData getTalentData() {
        return talentData;
    }

    @Inject(method = "copyFrom", at = @At("TAIL"))
    public void coyDataFrom(ServerPlayerEntity oldPlayer, boolean alive, CallbackInfo ci) {
        PlayerEntityAccessor newAccessor = this;
        if(oldPlayer instanceof PlayerEntityAccessor oldAccessor) {
            newAccessor.getTalentData().copyFrom(oldAccessor.getTalentData());
        }
        TalentManager.applyAllTalentEffects((PlayerEntity)(Object)this);
    }

    @Inject(method = "readCustomData", at = @At("TAIL"))
    public void readTalentData(ReadView nbt, CallbackInfo ci) {
        talentData.talents$readTalentData(nbt);
        TalentManager.applyAllTalentEffects((PlayerEntity)(Object)this);
    }

    @Inject(method = "writeCustomData", at = @At("TAIL"))
    public void writeTalentData(WriteView nbt, CallbackInfo ci) {
        talentData.talents$writeTalentData(nbt);
    }
}
