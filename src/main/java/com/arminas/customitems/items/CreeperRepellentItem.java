package com.arminas.customitems.items;

import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;

import java.util.List;

public class CreeperRepellentItem extends Item {
    private static final double REPEL_RADIUS = 16.0;
    private static final double FLEE_SPEED = 0.15;

    public CreeperRepellentItem(Settings settings) {
        super(settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, net.minecraft.entity.EquipmentSlot slot) {
        if (entity instanceof PlayerEntity player) {
            // Find all creepers within radius
            Vec3d playerPos = player.getPos();
            List<CreeperEntity> nearbyCreepers = world.getEntitiesByClass(
                CreeperEntity.class,
                Box.of(playerPos, REPEL_RADIUS * 2, REPEL_RADIUS * 2, REPEL_RADIUS * 2),
                creeper -> creeper.squaredDistanceTo(player) <= REPEL_RADIUS * REPEL_RADIUS
            );

            for (CreeperEntity creeper : nearbyCreepers) {
                // Cancel any fuse/explosion
                creeper.setFuseSpeed(-1);
                
                // Calculate direction away from player
                Vec3d awayDirection = creeper.getPos().subtract(playerPos).normalize();
                
                // Only apply if creeper is on ground (prevents flying)
                if (creeper.isOnGround()) {
                    // Get current velocity
                    Vec3d currentVel = creeper.getVelocity();
                    
                    // Apply gentle push away (only horizontal movement)
                    double pushX = awayDirection.x * FLEE_SPEED;
                    double pushZ = awayDirection.z * FLEE_SPEED;
                    
                    // Blend with current velocity to make it smooth
                    creeper.setVelocity(
                        currentVel.x * 0.5 + pushX,
                        currentVel.y, // Keep vertical velocity as-is
                        currentVel.z * 0.5 + pushZ
                    );
                    
                    // Make creeper face away from player
                    double angle = Math.atan2(awayDirection.z, awayDirection.x);
                    creeper.setYaw((float) (angle * 180.0 / Math.PI) - 90);
                    creeper.bodyYaw = creeper.getYaw();
                    creeper.headYaw = creeper.getYaw();
                }
                
                // Clear target so they don't try to walk towards player
                creeper.setTarget(null);
            }
        }

        super.inventoryTick(stack, world, entity, slot);
    }

     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}