package com.unbrushthepast.event;

import com.unbrushthepast.UnBrushThePast;
import com.unbrushthepast.archive.DiscoveryEntry;
import com.unbrushthepast.registry.ModAttachments;
import com.unbrushthepast.registry.RelicRegistry;
import com.unbrushthepast.relic.RelicData;

import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@EventBusSubscriber(modid = UnBrushThePast.MOD_ID)
public class CommandEvents {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
                    .withZone(ZoneId.systemDefault());

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {

        event.getDispatcher().register(
                Commands.literal("reliclist")
                        .executes(context -> {

                            var player = context.getSource().getPlayerOrException();

                            var archive = player.getData(
                                    ModAttachments.RELIC_ARCHIVE
                            );

                            player.sendSystemMessage(
                                    Component.literal(
                                            "§6UnBrush the Past Archive"
                                    )
                            );

                            player.sendSystemMessage(
                                    Component.literal(
                                            "Discovered: "
                                                    + archive.getDiscoveries().size()
                                                    + " / "
                                                    + RelicRegistry.getTotalRelics()
                                    )
                            );

                            for (DiscoveryEntry entry : archive.getDiscoveries().values()) {

                                RelicData relic = RelicRegistry.get(entry.relicId());

                                if (relic != null) {

                                    player.sendSystemMessage(
                                            Component.literal(
                                                    "✓ "
                                                            + relic.displayName()
                                                            + " §7("
                                                            + relic.rarity().name()
                                                            + ")"
                                            )
                                    );

                                    player.sendSystemMessage(
                                            Component.literal(
                                                    "  Found: "
                                                            + DATE_FORMAT.format(
                                                            Instant.ofEpochMilli(entry.timestamp())
                                                    )
                                            )
                                    );

                                }
                            }

                            return 1;
                        })
        );
    }
}