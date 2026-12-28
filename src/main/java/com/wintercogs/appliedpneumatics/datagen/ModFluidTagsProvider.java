package com.wintercogs.appliedpneumatics.datagen;

import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModFluidTagsProvider extends FluidTagsProvider
{
    public ModFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider)
    {
        super(output, provider, AppliedPneumatics.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider)
    {

    }

    @Override
    public @NotNull String getName()
    {
        return "AppliedPneumatics Fluid Tags";
    }
}
