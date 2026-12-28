package com.wintercogs.appliedpneumatics.datagen;

import appeng.client.api.model.parts.StaticPartModel;
import appeng.client.item.PortableCellColorTintSource;
import appeng.client.item.StorageCellStateTintSource;
import appeng.client.model.P2PFrequencyPartModel;
import appeng.client.model.StatusIndicatorPartModel;
import appeng.core.AppEng;
import appeng.datagen.providers.models.ModelSubProvider;
import appeng.datagen.providers.models.PartModelOutput;
import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import com.wintercogs.appliedpneumatics.common.init.APItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

public class ModItemModelProvider extends ModelSubProvider
{
    private static final TextureSlot LAYER3 = TextureSlot.create("layer3");
    private static final ModelTemplate FOUR_LAYERED_ITEM = ModelTemplates.createItem(
            "generated", TextureSlot.LAYER0, TextureSlot.LAYER1, TextureSlot.LAYER2, LAYER3);

    public ModItemModelProvider(BlockModelGenerators blockModels, ItemModelGenerators itemModels, PartModelOutput partModels)
    {
        super(blockModels, itemModels, partModels);
    }

    @Override
    protected void register()
    {
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_1K.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_4K.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_16K.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_64K.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_256K.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_1M.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_4M.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_16M.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_64M.get());
        cellWithOwnBaseAndAeLed(APItems.AIR_CELL_256M.get());
        portableCell(APItems.PORTABLE_AIR_CELL_1K, "appliedpneumatics:item/portable_cell_air_housing", "appliedpneumatics:item/portable_cell_side_1k");
        portableCell(APItems.PORTABLE_AIR_CELL_4K, "appliedpneumatics:item/portable_cell_air_housing", "appliedpneumatics:item/portable_cell_side_4k");
        portableCell(APItems.PORTABLE_AIR_CELL_16K, "appliedpneumatics:item/portable_cell_air_housing", "appliedpneumatics:item/portable_cell_side_16k");
        portableCell(APItems.PORTABLE_AIR_CELL_64K, "appliedpneumatics:item/portable_cell_air_housing", "appliedpneumatics:item/portable_cell_side_64k");
        portableCell(APItems.PORTABLE_AIR_CELL_256K, "appliedpneumatics:item/portable_cell_air_housing", "appliedpneumatics:item/portable_cell_side_256k");
        portableCell(APItems.PORTABLE_AIR_CELL_1M, "appliedpneumatics:item/portable_mega_cell_air_housing", "appliedpneumatics:item/portable_cell_side_1m");
        portableCell(APItems.PORTABLE_AIR_CELL_4M, "appliedpneumatics:item/portable_mega_cell_air_housing", "appliedpneumatics:item/portable_cell_side_4m");
        portableCell(APItems.PORTABLE_AIR_CELL_16M, "appliedpneumatics:item/portable_mega_cell_air_housing", "appliedpneumatics:item/portable_cell_side_16m");
        portableCell(APItems.PORTABLE_AIR_CELL_64M, "appliedpneumatics:item/portable_mega_cell_air_housing", "appliedpneumatics:item/portable_cell_side_64m");
        portableCell(APItems.PORTABLE_AIR_CELL_256M, "appliedpneumatics:item/portable_mega_cell_air_housing", "appliedpneumatics:item/portable_cell_side_256m");
        basicItem(APItems.VOLUME_CARD.get());
        basicItem(APItems.SECURITY_CARD.get());
        basicItem(APItems.VACUUM_CARD.get());
        basicItem(APItems.CHARGING_CARD.get());
        basicItem(APItems.AMADRON_WIRELESS_TERMINAL.get());
        basicItem(APItems.AMADRON_PATTERN.get());
        basicItem(APItems.AIR_CELL_SHELL.get());
        basicItem(APItems.MEGA_AIR_CELL_SHELL.get());
        basicItem(APItems.AMADRON_PROCESS_UPGRADE.get());

        p2pTunnel(APItems.AIR_P2P_TUNEL, "part/p2p/p2p_tunnel_air");
        p2pTunnel(APItems.HEAT_P2P_TUNEL, "part/p2p/p2p_tunnel_heat");
    }

    private void basicItem(Item item)
    {
        itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
    }

    /**
     * 生成便携气体单元的模型
     *
     * @param item    物品
     * @param housing layer2 纹理
     * @param side    layer3 纹理
     */
    protected void portableCell(ItemLike item, String housing, String side)
    {
        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.LAYER0, new Material(AppliedPneumatics.makeId("item/led/portable_cell_screen")))
                .put(TextureSlot.LAYER1, new Material(AppliedPneumatics.makeId("item/led/portable_cell_led")))
                .put(TextureSlot.LAYER2, new Material(Identifier.parse(housing)))
                .put(LAYER3, new Material(Identifier.parse(side)));

        Identifier modelId = FOUR_LAYERED_ITEM.create(item.asItem(), mapping, modelOutput);
        itemModels.itemModelOutput.accept(
                item.asItem(),
                ItemModelUtils.tintedModel(modelId, new PortableCellColorTintSource(), new StorageCellStateTintSource())
        );
    }

    // 快速注册带led灯状态的存储元件模型
    public void cellWithOwnBaseAndAeLed(Item item)
    {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        TextureMapping mapping = TextureMapping.layered(
                new Material(AppliedPneumatics.makeId("item/" + id.getPath())),
                new Material(AppliedPneumatics.makeId("item/led/storage_cell_led"))
        );
        Identifier modelId = ModelTemplates.TWO_LAYERED_ITEM.create(item, mapping, modelOutput);
        itemModels.itemModelOutput.accept(
                item,
                ItemModelUtils.tintedModel(modelId, ItemModelUtils.constantTint(-1), new StorageCellStateTintSource())
        );
    }

    private void p2pTunnel(ItemLike item, String partModelPath)
    {
        Identifier itemId = BuiltInRegistries.ITEM.getKey(item.asItem());
        blockModels.registerSimpleItemModel(item.asItem(), itemId.withPrefix("item/"));
        partModels.composite(
                item,
                new StaticPartModel.Unbaked(AppliedPneumatics.makeId(partModelPath)),
                new P2PFrequencyPartModel.Unbaked(),
                new StatusIndicatorPartModel.Unbaked(
                        AppEng.makeId("part/p2p_tunnel_status_has_channel"),
                        AppEng.makeId("part/p2p_tunnel_status_on"),
                        AppEng.makeId("part/p2p_tunnel_status_off")
                )
        );
    }

}
