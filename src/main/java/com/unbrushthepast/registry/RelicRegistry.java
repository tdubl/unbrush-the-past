package com.unbrushthepast.registry;

import com.unbrushthepast.relic.RelicData;
import com.unbrushthepast.relic.RelicRarity;

import java.util.List;

public class RelicRegistry {

    public static final List<RelicData> RELICS = List.of(

            new RelicData(
                    "ancient_coin",
                    "Ancient Coin",
                    RelicRarity.COMMON,
                    "A weathered coin from a forgotten civilization."
            ),

            new RelicData(
                    "runic_pouch",
                    "Runic Pouch",
                    RelicRarity.UNCOMMON,
                    "A small pouch containing remnants of ancient magic."
            ),

            new RelicData(
                    "cracked_crown",
                    "Cracked Crown",
                    RelicRarity.EPIC,
                    "The broken remains of a ruler lost to history."
            )
    );


    public static RelicData get(String id) {
        return RELICS.stream()
                .filter(relic -> relic.id().equals(id))
                .findFirst()
                .orElse(null);
    }


    public static int getTotalRelics() {
        return RELICS.size();
    }
}