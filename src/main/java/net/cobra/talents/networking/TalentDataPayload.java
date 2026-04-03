package net.cobra.talents.networking;

import net.cobra.talents.TalentsMod;
import net.cobra.talents.event.TalentManager;
import net.cobra.talents.util.Talents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record TalentDataPayload(int buttonIndex) implements CustomPayload {
    public static final Id<TalentDataPayload> ID = new Id<>(Identifier.of(TalentsMod.MOD_ID, "talents"));

    public static final PacketCodec<RegistryByteBuf, TalentDataPayload> CODEC =
            PacketCodecs.VAR_INT.xmap(TalentDataPayload::new, TalentDataPayload::buttonIndex).cast();

    public void handlePacket(ServerPlayNetworking.Context context) {
        switch (buttonIndex) {
            case 0 -> TalentManager.unlockTalent(context.player(), Talents.ATTACK);
            case 1 -> TalentManager.unlockTalent(context.player(), Talents.FIRE_SWORD);
            case 2 -> TalentManager.unlockTalent(context.player(), Talents.QUICK_HIT);
            case 3 -> TalentManager.unlockTalent(context.player(), Talents.ARMOR_PENETRATION);
            case 4 -> TalentManager.unlockTalent(context.player(), Talents.THUNDER);
            case 5 -> TalentManager.unlockTalent(context.player(), Talents.BLOW);
            case 6 -> TalentManager.unlockTalent(context.player(), Talents.CRITICAL_ARROW);
            case 7 -> TalentManager.unlockTalent(context.player(), Talents.MULTISHOT);
            case 8 -> TalentManager.unlockTalent(context.player(), Talents.FLAME);
            case 9 -> TalentManager.unlockTalent(context.player(), Talents.LIFE_STEAL);
            case 10 -> TalentManager.unlockTalent(context.player(), Talents.ARMOR);
            case 11 -> TalentManager.unlockTalent(context.player(), Talents.FIRM);
            case 12 -> TalentManager.unlockTalent(context.player(), Talents.TOUGH);
            case 13 -> TalentManager.unlockTalent(context.player(), Talents.HEALTH_BOOST);
            case 14 -> TalentManager.unlockTalent(context.player(), Talents.HEAL);
            case 15 -> TalentManager.unlockTalent(context.player(), Talents.FEATHER_FALL);
            case 16 -> TalentManager.unlockTalent(context.player(), Talents.PROTECTION);
            case 17 -> TalentManager.unlockTalent(context.player(), Talents.SHIELD);
            case 18 -> TalentManager.unlockTalent(context.player(), Talents.THORNS);
            case 19 -> TalentManager.unlockTalent(context.player(), Talents.RESILIENCE);
        }
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
