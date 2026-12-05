
package com.raktabor.abyssus.datagen;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.particle.ModParticles;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ParticleDescriptionProvider;

public class ModParticleProvider extends ParticleDescriptionProvider {

    public ModParticleProvider(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, fileHelper);
    }

    @Override
    protected void addDescriptions() {
        this.sprite(
                ModParticles.BEAM.get(),
                ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "beam")
        );
    }
}
