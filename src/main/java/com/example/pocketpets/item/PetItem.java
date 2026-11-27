package com.example.pocketpets.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public abstract class PetItem extends Item {
    private final String abilityDescription;

    public PetItem(Settings settings, String abilityDescription) {
        super(settings.maxCount(1).maxDamage(32)); // 32 uses before needing repair/food
        this.abilityDescription = abilityDescription;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal(abilityDescription).formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, type);
    }
}
