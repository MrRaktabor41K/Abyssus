
package com.raktabor.abyssus.item.AwakenedDreadmetalSwordItem;

import java.util.List;

import net.minecraft.world.item.ItemStack;

public final class SwordAbilities {

    private SwordAbilities() {}

    public enum Ability {



        WITHER(SwordConfig.WITHER_UNLOCK_LEVEL, "Иссушение I"),

        ENERGY_BEAM(SwordConfig.BEAM_UNLOCK_LEVEL, "Энергетический луч"),

        SPLASH(SwordConfig.SPLASH_UNLOCK_LEVEL, "Взрывная волна"),



        WITHER_UPGRADE(SwordConfig.WITHER_UPGRADE_LEVEL,"Иссушение II"),

        BEAM_CHAIN(SwordConfig.BEAM_CHAIN_LEVEL,"Цепной энергетический луч"),

        SPLASH_UPGRADE(SwordConfig.SPLASH_UPGRADE_LEVEL,"Усиленная взрывная волна");

        private final int unlockLevel;
        private final String displayName;

        Ability(int unlockLevel, String displayName) {
            this.unlockLevel = unlockLevel;
            this.displayName = displayName;
        }

        public int getUnlockLevel() {
            return unlockLevel;
        }

        public String getDisplayName() {
            return displayName;
        }
    }


    public static final List<Ability> ABILITIES = List.of(
            Ability.WITHER,
            Ability.ENERGY_BEAM,
            Ability.SPLASH,
            Ability.WITHER_UPGRADE,
            Ability.BEAM_CHAIN
    );


    public static boolean hasAbility(ItemStack stack, Ability ability) {
        return SwordProgression.getLevel(stack) >= ability.getUnlockLevel();
    }


    public static boolean hasUpgrade(ItemStack stack, Ability ability) {
        return hasAbility(stack, ability);
    }
}
