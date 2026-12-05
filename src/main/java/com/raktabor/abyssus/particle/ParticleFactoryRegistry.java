package com.raktabor.abyssus.particle;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.particle.custom.BeamParticle;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = Abyssus.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class ParticleFactoryRegistry {

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {

        event.registerSpriteSet(
                ModParticles.BEAM.get(),
                BeamParticle.Provider::new
        );
    }
}