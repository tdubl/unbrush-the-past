package com.unbrushthepast.registry;

import com.unbrushthepast.UnBrushThePast;
import com.unbrushthepast.item.RelicItem;

import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(UnBrushThePast.MOD_ID);

    public static final DeferredItem<RelicItem> ANCIENT_COIN =
            ITEMS.registerItem(
                    "ancient_coin",
                    properties -> new RelicItem(
                            properties,
                            "ancient_coin"
                    )
            );

    public static final DeferredItem<RelicItem> CRACKED_CROWN =
            ITEMS.registerItem(
                    "cracked_crown",
                    properties -> new RelicItem(
                            properties,
                            "cracked_crown"
                    )
            );

    public static final DeferredItem<RelicItem> RUNIC_POUCH =
            ITEMS.registerItem(
                    "runic_pouch",
                    properties -> new RelicItem(
                            properties,
                            "runic_pouch"
                    )
            );
}