package net.cobra.talents;

import net.cobra.talents.command.UnlockTalentCommand;
import net.cobra.talents.command.argument.TalentArgumentType;
import net.cobra.talents.event.TalentManager;
import net.cobra.talents.item.ModItems;
import net.cobra.talents.networking.ModC2SNetwork;
import net.cobra.talents.networking.TalentDataPayload;
import net.cobra.talents.util.Talent;
import net.cobra.talents.util.Talents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.ArgumentTypeRegistry;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.command.argument.serialize.ConstantArgumentSerializer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TalentsMod implements ModInitializer {
	public static final String MOD_ID = "combatmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
	public void onInitialize() {

		AttackEntityCallback.EVENT.register((playerEntity, world, hand, entity, entityHitResult) -> {
			if(!(entity instanceof LivingEntity target)) return ActionResult.PASS;
			if(playerEntity.getMainHandStack().isIn(ItemTags.SWORDS)){
				for (Talent t : TalentManager.getAllTalents()) {
					if (TalentManager.hasTalent(playerEntity, t)) {
						int lvl = TalentManager.getTalentLevel(playerEntity, t);
						t.effect().apply(playerEntity, target, lvl);
					}
				}
			}
			return ActionResult.PASS;
		});

		ServerPlayConnectionEvents.JOIN.register(((serverPlayNetworkHandler, packetSender, minecraftServer) -> {
			ServerPlayerEntity player = serverPlayNetworkHandler.getPlayer();
			TalentManager.applyAllTalentEffects(player);
		}));

		Talents.registerTalents();
		TalentManager.registerTalents(Talents.ATTACK, Talents.FIRE_SWORD, Talents.QUICK_HIT, Talents.ARMOR_PENETRATION, Talents.THUNDER,
				Talents.BLOW, Talents.CRITICAL_ARROW, Talents.MULTISHOT, Talents.FLAME, Talents.LIFE_STEAL,
				Talents.ARMOR, Talents.FIRM, Talents.TOUGH, Talents.HEALTH_BOOST, Talents.HEAL,
				Talents.FEATHER_FALL, Talents.PROTECTION, Talents.SHIELD, Talents.THORNS, Talents.RESILIENCE);
		ModItems.register();
		ModC2SNetwork.register();
		PayloadTypeRegistry.playC2S().register(TalentDataPayload.ID, TalentDataPayload.CODEC);
		ModC2SNetwork.registerServerC2S();

        CommandRegistrationCallback.EVENT.register(UnlockTalentCommand::register);

        ArgumentTypeRegistry.registerArgumentType(
                Identifier.of(MOD_ID, "talent"),
                TalentArgumentType.class,
                ConstantArgumentSerializer.of(TalentArgumentType::new)
        );
	}
}