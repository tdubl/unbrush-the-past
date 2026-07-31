package com.unbrushthepast.archive;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record DiscoveryEntry(
        String relicId,
        long timestamp
) {

    public static final Codec<DiscoveryEntry> CODEC =
            RecordCodecBuilder.create(instance ->
                    instance.group(
                            Codec.STRING.fieldOf("relicId")
                                    .forGetter(DiscoveryEntry::relicId),

                            Codec.LONG.fieldOf("timestamp")
                                    .forGetter(DiscoveryEntry::timestamp)

                    ).apply(instance, DiscoveryEntry::new)
            );
}