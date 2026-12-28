package com.wintercogs.appliedpneumatics.datagen;

import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import com.wintercogs.appliedpneumatics.common.init.APBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider
{

    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(output, lookupProvider, AppliedPneumatics.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        // 标记以下方块使用镐子挖掘更快
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(APBlocks.ME_PRESSURE_INTERFACE_BLOCK.get())
                .add(APBlocks.ME_AMADRON_PROCESS_STATION.get())
                .add(APBlocks.ME_TEMPERATURE_INTERFACE.get())
                .add(APBlocks.ME_AMADRON_EXTENDED_PROCESS_STATION.get());
    }
}
