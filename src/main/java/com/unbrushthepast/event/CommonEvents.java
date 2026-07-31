package com.unbrushthepast.event;

import com.unbrushthepast.UnBrushThePast;
import com.unbrushthepast.item.RelicItem;
import com.unbrushthepast.registry.ModAttachments;

import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;

@EventBusSubscriber(modid = UnBrushThePast.MOD_ID)
public class CommonEvents {

    @SubscribeEvent
    public static void onItemPickup(ItemEntityPickupEvent.Post event) {

        var player = event.getPlayer();
        var stack = event.getOriginalStack();

        if (stack.getItem() instanceof RelicItem relic) {

            var archive = player.getData(ModAttachments.RELIC_ARCHIVE);

            boolean discovered = archive.discover(
                    relic.getRelicId(),
                    player
            );

            }
        }
    }
