package com.raktabor.abyssus.particle.custom;


import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;

import org.jetbrains.annotations.Nullable;


public class BeamParticle extends TextureSheetParticle {

    protected BeamParticle(
            ClientLevel level,
            double x,
            double y,
            double z,
            double xd,
            double yd,
            double zd,
            SpriteSet sprites
    ) {
        super(level, x, y, z, xd, yd, zd);

        this.setSpriteFromAge(sprites);

        // Продолжительность жизни
        this.lifetime = 5;

        // Размер
        this.quadSize = 0.15F;

        // Скорость
        this.xd = xd;
        this.yd = yd;
        this.zd = zd;

        // Частица не должна падать
        this.gravity = 0;

        // Постепенное исчезновение
        this.alpha = 1.0F;
    }

    @Override
    public void tick() {
        super.tick();

        this.alpha = 1.0F - (float) this.age / this.lifetime;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {

        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Nullable
        @Override
        public Particle createParticle(
                SimpleParticleType type,
                ClientLevel level,
                double x,
                double y,
                double z,
                double xd,
                double yd,
                double zd
        ) {
            return new BeamParticle(
                    level, x, y, z,
                    xd, yd, zd,
                    this.sprites
            );
        }
    }
}