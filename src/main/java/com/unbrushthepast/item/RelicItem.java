package com.unbrushthepast.item;

import com.unbrushthepast.registry.RelicRegistry;
import com.unbrushthepast.relic.RelicData;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;

public class RelicItem extends Item {

    private final String relicId;

    public RelicItem(Properties properties, String relicId) {
        super(properties);
        this.relicId = relicId;
    }


    public String getRelicId() {
        return relicId;
    }


    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            TooltipDisplay tooltipDisplay,
            java.util.function.Consumer<Component> tooltipAdder,
            TooltipFlag flag
    ) {

        RelicData relic = RelicRegistry.get(relicId);

        if (relic != null) {

            tooltipAdder.accept(
                    Component.literal(
                            relic.rarity().name() + " Relic"
                    )
            );

            tooltipAdder.accept(
                    Component.literal(
                            relic.description()
                    )
            );
        }

        super.appendHoverText(
                stack,
                context,
                tooltipDisplay,
                tooltipAdder,
                flag
        );
    }
}