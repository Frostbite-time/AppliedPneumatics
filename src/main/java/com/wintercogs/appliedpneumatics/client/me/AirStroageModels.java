package com.wintercogs.appliedpneumatics.client.me;

import appeng.api.client.StorageCellModels;
import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import com.wintercogs.appliedpneumatics.common.init.APItems;
import net.minecraft.resources.Identifier;

public class AirStroageModels
{
    public static final Identifier AIR_CELL_MODEL_1K = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_1k");
    public static final Identifier AIR_CELL_MODEL_4K = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_4k");
    public static final Identifier AIR_CELL_MODEL_16K = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_16k");
    public static final Identifier AIR_CELL_MODEL_64K = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_64k");
    public static final Identifier AIR_CELL_MODEL_256K = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_256k");
    public static final Identifier AIR_CELL_MODEL_1M = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_1m");
    public static final Identifier AIR_CELL_MODEL_4M = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_4m");
    public static final Identifier AIR_CELL_MODEL_16M = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_16m");
    public static final Identifier AIR_CELL_MODEL_64M = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_64m");
    public static final Identifier AIR_CELL_MODEL_256M = Identifier.tryBuild(AppliedPneumatics.MODID, "block/drive/cells/air_cell_256m");

    public static void register()
    {
        StorageCellModels.registerModel(APItems.AIR_CELL_1K, AIR_CELL_MODEL_1K);
        StorageCellModels.registerModel(APItems.AIR_CELL_4K, AIR_CELL_MODEL_4K);
        StorageCellModels.registerModel(APItems.AIR_CELL_16K, AIR_CELL_MODEL_16K);
        StorageCellModels.registerModel(APItems.AIR_CELL_64K, AIR_CELL_MODEL_64K);
        StorageCellModels.registerModel(APItems.AIR_CELL_256K, AIR_CELL_MODEL_256K);
        StorageCellModels.registerModel(APItems.AIR_CELL_1M, AIR_CELL_MODEL_1M);
        StorageCellModels.registerModel(APItems.AIR_CELL_4M, AIR_CELL_MODEL_4M);
        StorageCellModels.registerModel(APItems.AIR_CELL_16M, AIR_CELL_MODEL_16M);
        StorageCellModels.registerModel(APItems.AIR_CELL_64M, AIR_CELL_MODEL_64M);
        StorageCellModels.registerModel(APItems.AIR_CELL_256M, AIR_CELL_MODEL_256M);

        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_1K, AIR_CELL_MODEL_1K);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_4K, AIR_CELL_MODEL_4K);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_16K, AIR_CELL_MODEL_16K);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_64K, AIR_CELL_MODEL_64K);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_256K, AIR_CELL_MODEL_256K);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_1M, AIR_CELL_MODEL_1M);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_4M, AIR_CELL_MODEL_4M);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_16M, AIR_CELL_MODEL_16M);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_64M, AIR_CELL_MODEL_64M);
        StorageCellModels.registerModel(APItems.PORTABLE_AIR_CELL_256M, AIR_CELL_MODEL_256M);
    }
}
