package net.cobra.talents.effect;

import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;

public class TalentEffects {

    private static final RegistryEntry<EntityAttribute> attackAttr = Registries.ATTRIBUTE.getEntry(EntityAttributes.ATTACK_DAMAGE.value());
    private static final RegistryEntry<EntityAttribute> quickHitAttr = Registries.ATTRIBUTE.getEntry(EntityAttributes.ATTACK_SPEED.value());
    private static final RegistryEntry<EntityAttribute> armorAttr = Registries.ATTRIBUTE.getEntry(EntityAttributes.ARMOR.value());
    private static final RegistryEntry<EntityAttribute> firmAttr = Registries.ATTRIBUTE.getEntry(EntityAttributes.KNOCKBACK_RESISTANCE.value());
    private static final RegistryEntry<EntityAttribute> toughAttr = Registries.ATTRIBUTE.getEntry(EntityAttributes.ARMOR_TOUGHNESS.value());
    private static final RegistryEntry<EntityAttribute> healthBoostAttr = Registries.ATTRIBUTE.getEntry(EntityAttributes.MAX_HEALTH.value());

    //Attack Effects
    public static final AttributeTalentEffect ATTACK = new AttributeTalentEffect(attackAttr, 2.5, EntityAttributeModifier.Operation.ADD_VALUE);

    public static final FireSwordTalentEffect FIRE_SWORD = new FireSwordTalentEffect();
    public static final AttributeTalentEffect QUICK_HIT = new AttributeTalentEffect(quickHitAttr, 2.5, EntityAttributeModifier.Operation.ADD_VALUE);
    public static final ArmorPenetrationTalentEffect ARMOR_BREAK = new ArmorPenetrationTalentEffect();
    public static final ThunderTalentEffect THUNDER = new ThunderTalentEffect();

    public static final BlowTalentEffect BLOW = new BlowTalentEffect();
    public static final ArrowTalentEffect CRITICAL_ARROW = new ArrowTalentEffect();
    public static final ArrowTalentEffect MULTISHOT = new ArrowTalentEffect();
    public static final FlameTalentEffect FLAME = new FlameTalentEffect();

    public static final LifeStealTalentEffect LIFE_STEAL = new LifeStealTalentEffect();

    //Defense
    public static final AttributeTalentEffect ARMOR = new AttributeTalentEffect(armorAttr, 1, EntityAttributeModifier.Operation.ADD_VALUE);

    public static final AttributeTalentEffect FIRM = new AttributeTalentEffect(firmAttr, 1, EntityAttributeModifier.Operation.ADD_VALUE);
    public static final AttributeTalentEffect TOUGH = new AttributeTalentEffect(toughAttr, 1, EntityAttributeModifier.Operation.ADD_VALUE);
    public static final AttributeTalentEffect HEALTH_BOOST = new AttributeTalentEffect(healthBoostAttr, 20, EntityAttributeModifier.Operation.ADD_VALUE);
    public static final HealTalentEffect HEAL = new HealTalentEffect();

    public static final FreefellTalentEffect FEATHER_FALL = new FreefellTalentEffect();
    public static final ProtectionTalentEffect PROTECTION = new ProtectionTalentEffect();
    public static final ShieldTalentEffect SHIELD = new ShieldTalentEffect();
    public static final ThornsTalentEffect THORNS = new ThornsTalentEffect();

    public static final ResilienceTalentEffect RESILIENCE = new ResilienceTalentEffect();
}
