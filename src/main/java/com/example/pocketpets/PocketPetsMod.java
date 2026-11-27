package com.example.pocketpets;

import com.example.pocketpets.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class PocketPetsMod implements ModInitializer {
    public static final String MOD_ID = "pocketpets";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Tracks players who recently used a launch pet and should ignore their next fall
    public static final Set<UUID> FALL_IMMUNE_PLAYERS = new HashSet<>();

    @Override
    public void onInitialize() {
        ModItems.registerItems();

        // Cancel fall damage once after using the Creeper Pet
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof ServerPlayerEntity player && source.isOf(DamageTypes.FALL)) {
                if (FALL_IMMUNE_PLAYERS.remove(player.getUuid())) {
                    return false; // Cancels fall damage
                }
            }
            return true;
        });

        LOGGER.info("Pocket Pets initialized!");
    }
}
