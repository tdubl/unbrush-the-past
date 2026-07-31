package com.unbrushthepast.relic;

public record RelicData(
        String id,
        String displayName,
        RelicRarity rarity,
        String description
) {
}