package net.cobra.talents.util;

import net.cobra.talents.effect.*;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class Talents {

   private static final Map<Identifier, Talent<?>> TALENTS = new HashMap<>();

   public static final Talent<AttributeTalentEffect> ATTACK = register(Talent.root("attack", TalentEffects.ATTACK, 0));

   public static final Talent<FireSwordTalentEffect> FIRE_SWORD = register(Talent.ofAttack("fire_sword", ATTACK, TalentEffects.FIRE_SWORD, 1));
   public static final Talent<AttributeTalentEffect> QUICK_HIT = register(Talent.ofAttack("quick_hit", FIRE_SWORD, TalentEffects.QUICK_HIT, 2));
   public static final Talent<ArmorPenetrationTalentEffect> ARMOR_PENETRATION = register(Talent.ofAttack("armor_penetration", QUICK_HIT, TalentEffects.ARMOR_BREAK, 3));
   public static final Talent<ThunderTalentEffect> THUNDER = register(Talent.ofAttack("thunder", ARMOR_PENETRATION, TalentEffects.THUNDER, 4));

   public static final Talent<BlowTalentEffect> BLOW = register(Talent.ofAttack("blow", ATTACK, TalentEffects.BLOW, 5));
   public static final Talent<ArrowTalentEffect> CRITICAL_ARROW = register(Talent.ofAttack("critical_arrow", BLOW, TalentEffects.CRITICAL_ARROW, 6));
   public static final Talent<ArrowTalentEffect> MULTISHOT = register(Talent.ofAttack("multishot", CRITICAL_ARROW,TalentEffects.MULTISHOT, 7));
   public static final Talent<FlameTalentEffect> FLAME = register(Talent.ofAttack("flame", MULTISHOT, TalentEffects.FLAME, 8));

   public static final Talent<LifeStealTalentEffect> LIFE_STEAL = register(Talent.ofAttack("life_steal", ATTACK, TalentEffects.LIFE_STEAL, 9));

   public static final Talent<AttributeTalentEffect> ARMOR = register(Talent.root("armor", TalentEffects.ARMOR, 10));

   public static final Talent<AttributeTalentEffect> FIRM = register(Talent.ofDefense("knockback_resistance", ARMOR, TalentEffects.FIRM, 11));
   public static final Talent<AttributeTalentEffect> TOUGH = register(Talent.ofDefense("tough_armor", FIRM, TalentEffects.TOUGH, 12));
   public static final Talent<AttributeTalentEffect> HEALTH_BOOST = register(Talent.ofDefense("health_boost", TOUGH, TalentEffects.HEALTH_BOOST, 13));
   public static final Talent<HealTalentEffect> HEAL = register(Talent.ofDefense("heal", HEALTH_BOOST, TalentEffects.HEAL, 14));

   public static final Talent<FreefellTalentEffect> FEATHER_FALL = register(Talent.ofDefense("feather_fall", ARMOR, TalentEffects.FEATHER_FALL, 15));
   public static final Talent<ProtectionTalentEffect> PROTECTION = register(Talent.ofDefense("protection", FEATHER_FALL, TalentEffects.PROTECTION, 16));
   public static final Talent<ShieldTalentEffect> SHIELD = register(Talent.ofDefense("shield", PROTECTION, TalentEffects.SHIELD, 17));
   public static final Talent<ThornsTalentEffect> THORNS = register(Talent.ofDefense("thorns", SHIELD, TalentEffects.THORNS, 18));

   public static final Talent<ResilienceTalentEffect> RESILIENCE = register(Talent.ofDefense("resilience", ARMOR, TalentEffects.RESILIENCE, 19));

   private static <E extends TalentEffect> Talent<E> register(Talent<E> talent) {
       TALENTS.put(talent.id(), talent);
       return talent;
   }

    public static Map<Identifier, Talent<?>> getTalents() {
        return TALENTS;
    }

    public static void registerTalents() {
    }
}
