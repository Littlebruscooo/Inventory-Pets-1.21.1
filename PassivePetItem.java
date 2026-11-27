package com.example.pocketpets.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import java.util.function.Supplier;

public class PassivePetItem extends BasePetItem {
    private final Supplier<StatusEffectInstance[]> effectsSupplier;

    public PassivePetItem(Settings settings, Item favoriteFood, Supplier<StatusEffectInstance[]> effectsSupplier) {
        super(settings, favoriteFood);
        this.effectsSupplier = effectsSupplier;
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isClient && entity instanceof PlayerEntity player && slot < 9) { // Hotbar only
            if (world.getTime() % 80 == 0) { // Every 4 seconds
                if (tryFeedOrConsume(world, player, stack)) {
                    for (StatusEffectInstance effect : effectsSupplier.get()) {
                        player.addStatusEffect(effect);
                    }
                }
            }
        }
    }
}
