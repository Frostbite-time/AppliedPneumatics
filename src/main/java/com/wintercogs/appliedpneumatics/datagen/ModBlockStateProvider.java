package com.wintercogs.appliedpneumatics.datagen;

import appeng.datagen.providers.models.ModelSubProvider;
import appeng.datagen.providers.models.PartModelOutput;
import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import com.wintercogs.appliedpneumatics.common.init.APBlockStates;
import com.wintercogs.appliedpneumatics.common.init.APBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.neoforged.neoforge.registries.DeferredBlock;


public class ModBlockStateProvider extends ModelSubProvider
{

    public ModBlockStateProvider(BlockModelGenerators blockModels, ItemModelGenerators itemModels, PartModelOutput partModels)
    {
        super(blockModels, itemModels, partModels);
    }

    @Override
    protected void register()
    {
        blockWithItem(APBlocks.ME_PRESSURE_INTERFACE_BLOCK);
        cubeAllPerState(APBlocks.ME_TEMPERATURE_INTERFACE, APBlockStates.TEMP_STATE);
        blockWithItem(APBlocks.ME_AMADRON_PROCESS_STATION);
        blockWithItem(APBlocks.ME_AMADRON_EXTENDED_PROCESS_STATION);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock)
    {
        blockModels.createTrivialCube(deferredBlock.get());
    }

    /**
     * 为某个方块的枚举属性生成：
     * - blockstates/<id>.json（每个取值一个 variant）
     * - models/block/<id>/<state>.json（cube_all）
     * - items/<id>.json（指向默认状态对应的 block 模型）
     * <p>
     * 贴图路径：textures/block/<id>/<state>.png
     */
    public <E extends Enum<E> & StringRepresentable>
    void cubeAllPerState(DeferredBlock<? extends Block> defBlock, EnumProperty<E> prop)
    {
        Block block = defBlock.get();

        var def = block.getStateDefinition();
        if (!def.getProperties().contains(prop))
        {
            throw new IllegalArgumentException("Block " + block + " does not contain property " + prop.getName());
        }

        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        PropertyDispatch.C1<MultiVariant, E> dispatch = PropertyDispatch.initial(prop);

        E defaultVal = block.defaultBlockState().getValue(prop);
        Identifier defaultModel = null;

        for (E value : prop.getPossibleValues())
        {
            String state = value.getSerializedName();
            Identifier modelId = AppliedPneumatics.makeId("block/" + id.getPath() + "/" + state);
            // 方块模型：models/block/<id>/<state>.json，纹理：textures/block/<id>/<state>.png
            ModelTemplates.CUBE_ALL.create(modelId, TextureMapping.cube(new Material(modelId)), modelOutput);

            dispatch.select(value, BlockModelGenerators.plainVariant(modelId));

            if (value == defaultVal) defaultModel = modelId;         // 记住默认状态的模型
        }

        blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(dispatch));

        // 物品模型指向默认方块模型
        blockModels.registerSimpleItemModel(block, defaultModel);
    }

}
