package com.wintercogs.appliedpneumatics.common.init;

import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import com.wintercogs.appliedpneumatics.common.blocks.MEAmadronProcessStation;
import com.wintercogs.appliedpneumatics.common.blocks.MEPressureInterfaceBlock;
import com.wintercogs.appliedpneumatics.common.blocks.METemperatureInterface;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class APBlocks
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AppliedPneumatics.MODID);

    // ME气压接口
    public static final DeferredBlock<MEPressureInterfaceBlock> ME_PRESSURE_INTERFACE_BLOCK = registerBlock("me_pressure_interface_block",
            MEPressureInterfaceBlock::new);

    // ME亚马龙处理站
    public static final DeferredBlock<MEAmadronProcessStation> ME_AMADRON_PROCESS_STATION = registerBlock("me_amadron_process_station",
            MEAmadronProcessStation::new);

    // 扩展亚马龙处理站
    public static final DeferredBlock<MEAmadronProcessStation> ME_AMADRON_EXTENDED_PROCESS_STATION = registerBlock("me_amadron_extended_process_station",
            MEAmadronProcessStation::new);

    // ME温控接口
    public static final DeferredBlock<METemperatureInterface> ME_TEMPERATURE_INTERFACE = registerBlock("me_temperature_interface",
            METemperatureInterface::new);

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> factory)
    {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, factory, props -> props.strength(2f));
        APItems.ITEMS.registerSimpleBlockItem(toReturn);
        return toReturn;
    }

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
