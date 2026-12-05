
package com.raktabor.abyssus.item.AwakenedDreadmetalSwordItem;

import com.raktabor.abyssus.particle.ModParticles;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;

public final class SwordAbilityHandler {

    private SwordAbilityHandler() {}


    public static void activate(ServerPlayer player, LivingEntity target, ItemStack sword) {

        if (!(target.level() instanceof ServerLevel)) {
            return;
        }

        if (SwordAbilities.hasAbility(sword, SwordAbilities.Ability.WITHER)) {
            applyWither(sword, target);
        }

        if (SwordAbilities.hasAbility(sword, SwordAbilities.Ability.ENERGY_BEAM)) {
            shootBeam(player, target, sword);
        }

        if (SwordAbilities.hasAbility(sword, SwordAbilities.Ability.SPLASH)) {
            splashDamage(player, target, sword);
        }
    }

    private static void applyWither(ItemStack sword, LivingEntity target) {

        boolean upgraded = SwordAbilities.hasUpgrade(sword, SwordAbilities.Ability.WITHER_UPGRADE);

        int amplifier = upgraded ? SwordConfig.WITHER_UPGRADED_AMPLIFIER : SwordConfig.WITHER_AMPLIFIER;

        target.addEffect(new MobEffectInstance(MobEffects.WITHER, SwordConfig.WITHER_DURATION, amplifier));
    }



    private static void shootBeam(ServerPlayer player, LivingEntity originalTarget, ItemStack sword) {

        ServerLevel world = player.serverLevel();

        boolean upgraded = SwordAbilities.hasUpgrade(sword, SwordAbilities.Ability.BEAM_CHAIN);

        int maxTargets = upgraded ? SwordConfig.BEAM_UPGRADED_TARGETS : SwordConfig.BEAM_TARGETS;

        float damage = upgraded ? SwordConfig.BEAM_UPGRADED_DAMAGE : SwordConfig.BEAM_DAMAGE;

        List<LivingEntity> targets = world.getEntitiesOfClass(LivingEntity.class, originalTarget.getBoundingBox().inflate(SwordConfig.BEAM_RADIUS),
                entity ->
                        entity.isAlive()
                        && entity.isAttackable()
                        && entity != player
                        && entity != originalTarget
                        && !entity.isAlliedTo(player)
        );


        targets.sort(Comparator.comparingDouble(originalTarget::distanceToSqr));

        int targetCount = Math.min(maxTargets, targets.size());

        for (int i = 0; i < targetCount; i++) {

            LivingEntity target = targets.get(i);

            drawBeam(world, originalTarget, target);

            applyAbilityDamage(target, player, damage);
        }
    }



    private static void drawBeam(ServerLevel world, LivingEntity startEntity, LivingEntity endEntity) {

        Vec3 start = startEntity.position().add(
                0,
                startEntity.getBbHeight() / 2,
                0
        );

        Vec3 end = endEntity.position().add(
                0,
                endEntity.getBbHeight() / 2,
                0
        );

        Vec3 direction = end.subtract(start);

        double distance = direction.length();

        if (distance <= 0) {return;}

        direction = direction.normalize();

        for (
                double d = 0;
                d < distance;
                d += SwordConfig.BEAM_PARTICLE_STEP
        ) {

            Vec3 pos = start.add(direction.scale(d));

            world.sendParticles(
                    ModParticles.BEAM.get(),
                    pos.x,
                    pos.y,
                    pos.z,
                    1,
                    0,
                    0,
                    0,
                    0
            );
        }
    }


    private static void splashDamage(ServerPlayer player, LivingEntity target, ItemStack sword) {

        ServerLevel world = player.serverLevel();

        boolean upgraded = SwordAbilities.hasUpgrade(sword, SwordAbilities.Ability.SPLASH);

        float damage = upgraded ? SwordConfig.SPLASH_UPGRADED_DAMAGE : SwordConfig.SPLASH_DAMAGE;

        List<LivingEntity> targets = world.getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(SwordConfig.SPLASH_RADIUS),
                entity ->
                        entity != target
                        && entity != player
                        && entity.isAlive()
                        && !entity.isAlliedTo(player)
        );

        for (LivingEntity entity : targets) {

            applyAbilityDamage(entity, player, damage);
        }
    }


    private static final ThreadLocal<Boolean> APPLYING_DAMAGE =
            ThreadLocal.withInitial(() -> false);

    public static boolean isApplyingDamage() {
        return APPLYING_DAMAGE.get();
    }

    private static void applyAbilityDamage(LivingEntity target, ServerPlayer player, float damage) {

        boolean previous = APPLYING_DAMAGE.get();

        try {

            APPLYING_DAMAGE.set(true);

            target.hurt(player.damageSources().magic(), damage);

        } finally {

            APPLYING_DAMAGE.set(previous);
        }
    }
}
