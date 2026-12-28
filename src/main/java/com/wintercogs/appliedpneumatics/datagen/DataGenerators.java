package com.wintercogs.appliedpneumatics.datagen;


import appeng.datagen.providers.models.AE2ModelProvider;
import com.mojang.logging.LogUtils;
import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = AppliedPneumatics.MODID)
public class DataGenerators
{
    public static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event)
    {
        LOGGER.info("数据生成启动");
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // 生成方块战利品表
        event.addProvider(new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        // 生成物品、方块与部件模型
        event.addProvider(AE2ModelProvider.create(
                AppliedPneumatics.MODID,
                ModBlockStateProvider::new,
                ModItemModelProvider::new
        ).create(packOutput));

        // 生成方块、物品、流体、数据组件标签
        BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(packOutput, lookupProvider);
        event.addProvider(blockTagsProvider);
        event.addProvider(new ModItemTagProvider(packOutput, lookupProvider));
        event.addProvider(new ModFluidTagsProvider(packOutput, lookupProvider));
        event.addProvider(new ModDataComponentTypeTagProvider(packOutput, lookupProvider));

        // 生成配方表
        event.addProvider(new ModRecipeProvider.Runner(packOutput, lookupProvider));

    }
}
