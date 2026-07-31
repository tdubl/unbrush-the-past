package com.unbrushthepast;

import com.unbrushthepast.registry.ModItems;
import com.unbrushthepast.registry.ModAttachments;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(UnBrushThePast.MOD_ID)
public class UnBrushThePast {

    public static final String MOD_ID = "unbrushthepast";

    public UnBrushThePast(IEventBus modEventBus) {

        ModItems.ITEMS.register(modEventBus);
        ModAttachments.ATTACHMENTS.register(modEventBus);

    }
}