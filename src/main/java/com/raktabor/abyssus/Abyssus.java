package com.raktabor.abyssus;

import com.raktabor.abyssus.block.ModBlocks;
import com.raktabor.abyssus.component.ModDataComponents;
import com.raktabor.abyssus.item.ModItems;
import com.raktabor.abyssus.particle.ModParticles;
import com.raktabor.abyssus.ModCreativeModeTab;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


@Mod(Abyssus.MOD_ID)
public class Abyssus {

    public static final String MOD_ID = "abyssus";


    public Abyssus(FMLJavaModLoadingContext context) {

        IEventBus modEventBus = context.getModEventBus();


        ModItems.ITEMS.register(modEventBus);

        ModParticles.PARTICLE_TYPES.register((modEventBus));

        ModBlocks.BLOCKS.register(modEventBus);

        ModCreativeModeTab.register(modEventBus);

        ModDataComponents.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);


    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }





    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}
