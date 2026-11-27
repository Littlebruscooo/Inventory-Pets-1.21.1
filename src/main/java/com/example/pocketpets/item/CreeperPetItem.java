package com.example.pocketpets.item;

import com.example.pocketpets.PocketPetsMod;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CreeperPetItem extends PetItem {

    public CreeperPetItem(Settings settings) {
        super(settings, "Right-click: Explode upward with no fall damage");
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!world.isClient) {
            // Launch the player upward and slightly forward
            Vec3d look = user.getRotationVector();
            user.setVelocity(look.x * 0.6, 1.35, look.z * 0.6);
            user.velocityModified = true;

            // Grant one-time fall damage immunity
            PocketPetsMod.FALL_IMMUNE_PLAYERS.add(user.getUuid());

            // Play explosion sound & particles without destroying blocks or hurting the player
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 1.0F, 1.0F);

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.EXPLOSION_EMITTER,
                        user.getX(), user.getY(), user.getZ(), 1, 0, 0, 0, 0);
            }

            // Cooldown (1.5 seconds) and durability cost
            user.getItemCooldownManager().set(this, 30);
            stack.damage(1, user, hand == Hand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
        }

        return TypedActionResult.success(stack, world.isClient());
    }
}
