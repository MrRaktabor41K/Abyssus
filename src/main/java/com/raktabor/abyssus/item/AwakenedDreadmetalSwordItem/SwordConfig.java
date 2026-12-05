
package com.raktabor.abyssus.item.AwakenedDreadmetalSwordItem;

public final class SwordConfig {

    private SwordConfig() {}

    // =====================================
    // PROGRESSION
    // =====================================

    public static final int MAX_LEVEL = 10;
    public static final int START_LEVEL = 1;
    public static final int START_XP = 0;

    // Опыт за убийство
    public static final int MIN_KILL_XP = 10;
    public static final int MAX_KILL_XP = 20;

    // Формула опыта
    // Уровень 1: 200 XP
    // Уровень 2: 400 XP
    // Уровень 3: 600 XP

    public static final int BASE_REQUIRED_XP = 200;
    public static final int XP_PER_LEVEL = 200;

    // =====================================
    // WITHER
    // =====================================

    public static final int WITHER_UNLOCK_LEVEL = 3;
    public static final int WITHER_UPGRADE_LEVEL = 10;

    public static final int WITHER_DURATION = 80;

    public static final int WITHER_AMPLIFIER = 0;
    public static final int WITHER_UPGRADED_AMPLIFIER = 1;

    // =====================================
    // ENERGY BEAM
    // =====================================

    public static final int BEAM_UNLOCK_LEVEL = 5;
    public static final int BEAM_CHAIN_LEVEL = 10;

    public static final double BEAM_RADIUS = 6.0;
    public static final double BEAM_PARTICLE_STEP = 0.01;

    public static final float BEAM_DAMAGE = 3.0F;
    public static final float BEAM_UPGRADED_DAMAGE = 5.0F;

    public static final int BEAM_TARGETS = 1;
    public static final int BEAM_UPGRADED_TARGETS = 2;

    // =====================================
    // SPLASH
    // =====================================

    public static final int SPLASH_UNLOCK_LEVEL = 8;
    public static final int SPLASH_UPGRADE_LEVEL = 10;


    public static final double SPLASH_RADIUS = 3.0;

    public static final float SPLASH_DAMAGE = 4.0F;
    public static final float SPLASH_UPGRADED_DAMAGE = 6.0F;
}
