package net.cobra.talents.networking;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class ModC2SNetwork {

    public static void registerServerC2S(){
        ServerPlayNetworking.registerGlobalReceiver(TalentDataPayload.ID, TalentDataPayload::handlePacket);
    }

    public static void register() {

    }

}
