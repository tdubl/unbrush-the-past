package com.unbrushthepast.archive;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;

public class RelicArchive {

    private final Map<String, DiscoveryEntry> discoveries = new HashMap<>();


    public static final MapCodec<RelicArchive> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    instance.group(

                            Codec.unboundedMap(
                                            Codec.STRING,
                                            DiscoveryEntry.CODEC
                                    )
                                    .fieldOf("discoveries")
                                    .forGetter(
                                            archive -> archive.discoveries
                                    )

                    ).apply(instance, discoveries -> {

                        RelicArchive archive = new RelicArchive();
                        archive.discoveries.putAll(discoveries);
                        return archive;

                    })
            );


    public boolean discover(String relicId, Player player) {

        if (discoveries.containsKey(relicId)) {
            return false;
        }

        discoveries.put(
                relicId,
                new DiscoveryEntry(
                        relicId,
                        System.currentTimeMillis()
                )
        );

        return true;
    }


    public Map<String, DiscoveryEntry> getDiscoveries() {
        return discoveries;
    }


    public int size() {
        return discoveries.size();
    }
}