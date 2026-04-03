package net.cobra.talents.client;

import net.cobra.talents.client.gui.screen.TalentKeyBinding;
import net.fabricmc.api.ClientModInitializer;

public class TalentsModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TalentKeyBinding.register();
    }
}
