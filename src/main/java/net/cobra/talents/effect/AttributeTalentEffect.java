package net.cobra.talents.effect;

import net.cobra.talents.TalentsMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class AttributeTalentEffect implements TalentEffect {
    private final RegistryEntry<EntityAttribute> attribute;
    private final double baseValue;
    private final EntityAttributeModifier.Operation operation;

    public AttributeTalentEffect(RegistryEntry<EntityAttribute> attribute, double baseValue, EntityAttributeModifier.Operation operation) {
        this.attribute = attribute;
        this.baseValue = baseValue;
        this.operation = operation;
    }

    @Override
    public void apply(PlayerEntity user, LivingEntity target, int level) {
        EntityAttributeInstance instance = user.getAttributeInstance(attribute);
        if(instance == null) {
            return;
        }

        Identifier attrbuteIdentifier = Registries.ATTRIBUTE.getId(attribute.value());
        String path = attrbuteIdentifier.getPath() + "_talent_boost";
        Identifier identifier = Identifier.of(TalentsMod.MOD_ID, path);

        instance.getModifiers().stream()
                .filter(entityAttributeModifier -> entityAttributeModifier.idMatches(identifier)).forEach(instance::removeModifier);

        EntityAttributeModifier modifier = new EntityAttributeModifier(identifier, baseValue + level, operation);
        instance.addPersistentModifier(modifier);
    }
}
