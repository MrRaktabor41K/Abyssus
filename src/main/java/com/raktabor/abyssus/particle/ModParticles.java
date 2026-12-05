package com.raktabor.abyssus.particle;

import com.raktabor.abyssus.Abyssus;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, Abyssus.MOD_ID);

    public static final RegistryObject<SimpleParticleType> BEAM =
            PARTICLE_TYPES.register("beam", () -> new SimpleParticleType(false));
}