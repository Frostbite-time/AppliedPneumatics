package com.wintercogs.appliedpneumatics.common.init;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.upgrades.Upgrades;
import appeng.core.AEConfig;
import appeng.items.parts.PartItem;
import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import com.wintercogs.appliedpneumatics.common.items.AirStorageCell;
import com.wintercogs.appliedpneumatics.common.items.AmadronProcessUpgradeItem;
import com.wintercogs.appliedpneumatics.common.items.AmadronWirelessTerminalItem;
import com.wintercogs.appliedpneumatics.common.items.PortableAirStorageCell;
import com.wintercogs.appliedpneumatics.common.me.crafting.AmadronPatternDetails;
import com.wintercogs.appliedpneumatics.common.me.p2p.AirP2PTunnelPart;
import com.wintercogs.appliedpneumatics.common.me.p2p.HeatP2PTunnelPart;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;


public class APItems
{
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AppliedPneumatics.MODID);

    private static List<DeferredItem<AirStorageCell>> CELLS = new ArrayList<>();
    private static List<DeferredItem<PortableAirStorageCell>> PORTABLE_CELLS = new ArrayList<>();

    // 存储外壳-普通
    public static final DeferredItem<Item> AIR_CELL_SHELL = ITEMS.registerSimpleItem("air_cell_shell");

    // 存储外壳-MEGA
    public static final DeferredItem<Item> MEGA_AIR_CELL_SHELL = ITEMS.registerSimpleItem("mega_air_cell_shell");

    // 气体元件 1K ~ 256M
    public static final DeferredItem<AirStorageCell> AIR_CELL_1K = registerCell("air_cell_1k",
            props -> new AirStorageCell(props.stacksTo(1),
                    0.5f, // 待机能耗
                    1 // 总字节数量（单位：千）
            ));

    public static final DeferredItem<AirStorageCell> AIR_CELL_4K = registerCell("air_cell_4k",
            props -> new AirStorageCell(props.stacksTo(1),
                    1.0f,
                    4));

    public static final DeferredItem<AirStorageCell> AIR_CELL_16K = registerCell("air_cell_16k",
            props -> new AirStorageCell(props.stacksTo(1),
                    1.5f,
                    16));

    public static final DeferredItem<AirStorageCell> AIR_CELL_64K = registerCell("air_cell_64k",
            props -> new AirStorageCell(props.stacksTo(1),
                    2.0f,
                    64));

    public static final DeferredItem<AirStorageCell> AIR_CELL_256K = registerCell("air_cell_256k",
            props -> new AirStorageCell(props.stacksTo(1),
                    2.5f,
                    256));

    public static final DeferredItem<AirStorageCell> AIR_CELL_1M = registerCell("air_cell_1m",
            props -> new AirStorageCell(props.stacksTo(1),
                    3.0f,
                    1024));

    public static final DeferredItem<AirStorageCell> AIR_CELL_4M = registerCell("air_cell_4m",
            props -> new AirStorageCell(props.stacksTo(1),
                    3.5f,
                    4096));

    public static final DeferredItem<AirStorageCell> AIR_CELL_16M = registerCell("air_cell_16m",
            props -> new AirStorageCell(props.stacksTo(1),
                    4.0f,
                    16384));

    public static final DeferredItem<AirStorageCell> AIR_CELL_64M = registerCell("air_cell_64m",
            props -> new AirStorageCell(props.stacksTo(1),
                    4.5f,
                    65536));

    public static final DeferredItem<AirStorageCell> AIR_CELL_256M = registerCell("air_cell_256m",
            props -> new AirStorageCell(props.stacksTo(1),
                    5.0f,
                    262144));

    // 便携元件
    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_1K = registerPortableCell("portable_air_cell_1k",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff, // 默认颜色
                    0.5f,     // 待机能耗
                    1));      // 千字节容量

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_4K = registerPortableCell("portable_air_cell_4k",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    1.0f,
                    4));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_16K = registerPortableCell("portable_air_cell_16k",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    1.5f,
                    16));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_64K = registerPortableCell("portable_air_cell_64k",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    2.0f,
                    64));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_256K = registerPortableCell("portable_air_cell_256k",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    2.5f,
                    256));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_1M = registerPortableCell("portable_air_cell_1m",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    3.0f,
                    1024));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_4M = registerPortableCell("portable_air_cell_4m",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    3.5f,
                    4096));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_16M = registerPortableCell("portable_air_cell_16m",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    4.0f,
                    16384));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_64M = registerPortableCell("portable_air_cell_64m",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    4.5f,
                    65536));

    public static final DeferredItem<PortableAirStorageCell> PORTABLE_AIR_CELL_256M = registerPortableCell("portable_air_cell_256m",
            props -> new PortableAirStorageCell(APMenus.PORTABLE_AIR_CELL_TYPE,
                    props.stacksTo(1),
                    0x80caff,
                    5.0f,
                    262144));

    // 空气p2p通道
    public static final DeferredItem<PartItem<AirP2PTunnelPart>> AIR_P2P_TUNEL = ITEMS.registerItem("air_p2p_tunel",
            props -> new PartItem<>(props, AirP2PTunnelPart.class, AirP2PTunnelPart::new));

    // 热量p2p通道
    public static final DeferredItem<PartItem<HeatP2PTunnelPart>> HEAT_P2P_TUNEL = ITEMS.registerItem("heat_p2p_tunel",
            props -> new PartItem<>(props, HeatP2PTunnelPart.class, HeatP2PTunnelPart::new));

    // 容量卡 (实际类型为UpgradeCardItem)
    public static final DeferredItem<Item> VOLUME_CARD = ITEMS.registerItem("volume_card",
            Upgrades::createUpgradeCardItem);

    // 安全卡
    public static final DeferredItem<Item> SECURITY_CARD = ITEMS.registerItem("security_card",
            Upgrades::createUpgradeCardItem);

    // 真空卡
    public static final DeferredItem<Item> VACUUM_CARD = ITEMS.registerItem("vacuum_card",
            Upgrades::createUpgradeCardItem);

    // 充气卡
    public static final DeferredItem<Item> CHARGING_CARD = ITEMS.registerItem("charging_card",
            Upgrades::createUpgradeCardItem);

    // 亚马龙无线终端
    public static final DeferredItem<AmadronWirelessTerminalItem> AMADRON_WIRELESS_TERMINAL = ITEMS.registerItem("amadron_wireless_terminal",
            props -> new AmadronWirelessTerminalItem(AEConfig.instance().getWirelessTerminalBattery(), props.stacksTo(1)));

    // 亚马龙样板
    public static final DeferredItem<Item> AMADRON_PATTERN = ITEMS.registerItem("amadron_pattern",
            props -> PatternDetailsHelper.encodedPatternItemBuilder(AmadronPatternDetails::new).invalidPatternTooltip(AmadronPatternDetails::getInvalidPatternTooltip).build(props));

    // 亚马龙处理站升级
    public static final DeferredItem<Item> AMADRON_PROCESS_UPGRADE = ITEMS.registerItem("amadron_process_upgrade",
            AmadronProcessUpgradeItem::new);

    public static List<DeferredItem<AirStorageCell>> getCELLS()
    {
        return Collections.unmodifiableList(CELLS);
    }

    public static List<DeferredItem<PortableAirStorageCell>> getPortableCells()
    {
        return Collections.unmodifiableList(PORTABLE_CELLS);
    }

    public static DeferredItem<AirStorageCell> registerCell(String name, Function<Item.Properties, AirStorageCell> factory)
    {
        var cell = ITEMS.registerItem(name, factory);
        CELLS.add(cell);
        return cell;
    }

    public static DeferredItem<PortableAirStorageCell> registerPortableCell(String name, Function<Item.Properties, PortableAirStorageCell> factory)
    {
        var cell = ITEMS.registerItem(name, factory);
        PORTABLE_CELLS.add(cell);
        return cell;
    }

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
