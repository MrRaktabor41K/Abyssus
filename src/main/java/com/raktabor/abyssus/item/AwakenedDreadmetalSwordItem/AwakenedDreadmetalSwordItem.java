
package com.raktabor.abyssus.item.AwakenedDreadmetalSwordItem;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.particle.ModParticles;
import com.raktabor.abyssus.component.ModDataComponents;
import com.raktabor.abyssus.item.ModToolTiers;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Unbreakable;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.phys.Vec3;

import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Comparator;
import java.util.List;

@Mod.EventBusSubscriber(modid = Abyssus.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AwakenedDreadmetalSwordItem extends SwordItem {


    private static final ItemAttributeModifiers BASE_ATTRIBUTES =
        SwordItem.createAttributes(ModToolTiers.DREADMETAL, 3, -2.4F);


    public AwakenedDreadmetalSwordItem(Properties properties) {

        super(Tiers.IRON, properties
                        .attributes(BASE_ATTRIBUTES)
                        .component(DataComponents.UNBREAKABLE, new Unbreakable(true)));
    }


    @SubscribeEvent
    public static void onKill(LivingDeathEvent event) {

        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
            return;
        }

        ItemStack sword = player.getMainHandItem();

        if (!(sword.getItem() instanceof AwakenedDreadmetalSwordItem)) {
            return;
        }

        int xp = player.getRandom().nextInt(SwordConfig.MIN_KILL_XP, SwordConfig.MAX_KILL_XP);

        SwordProgression.addXP(sword, xp);
    }



    @SubscribeEvent
    public static void onAttack(LivingHurtEvent event) {

        if (SwordAbilityHandler.isApplyingDamage()) {
            return;
        }

        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
            return;
        }

        ItemStack sword = player.getMainHandItem();

        if (!(sword.getItem() instanceof AwakenedDreadmetalSwordItem)) {
            return;
        }

        SwordAbilityHandler.activate(player,event.getEntity(),sword);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);

        int level = SwordProgression.getLevel(stack);
        int xp = SwordProgression.getXP(stack);


        tooltip.add(Component.literal("§5Level: " + level));


        if (level < SwordConfig.MAX_LEVEL) {
            tooltip.add(Component.literal("§7XP: " + xp + " / " + SwordProgression.getRequiredXP(level)));
        } else {
            tooltip.add(Component.literal("§6MAX LEVEL"));
        }


        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.literal("§8Зажмите Shift, чтобы увидеть улучшения"));
            return;
        }


        tooltip.add(Component.literal("§5Улучшения:"));

        for (SwordAbilities.Ability ability : SwordAbilities.ABILITIES) {
            boolean unlocked = SwordAbilities.hasAbility(stack, ability);

            if (unlocked) {
                tooltip.add(Component.literal("§7✦ " + ability.getDisplayName()));
            } else {
                tooltip.add(
                        Component.literal("§8✧ " + ability.getDisplayName()+ " §8("+ ability.getUnlockLevel()+ " уровень)"));
            }
        }
    }
}
