package com.arminas.customitems.items;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.entity.JukeboxBlockEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MusicDiscOfLoveItem extends Item {
    private static final int BREED_RADIUS = 30;
    
    public MusicDiscOfLoveItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        BlockState state = world.getBlockState(pos);
        
        // Check if clicking on a jukebox
        if (state.isOf(Blocks.JUKEBOX)) {
            BlockState jukeboxState = world.getBlockState(pos);
            
            // Only insert if jukebox is empty
            if (!jukeboxState.get(JukeboxBlock.HAS_RECORD)) {
                ItemStack stack = context.getStack();
                
                if (!world.isClient) {
                    // Insert the disc - in 1.21.8, we need to use the block entity directly
                    if (world.getBlockEntity(pos) instanceof JukeboxBlockEntity jukebox) {
                        jukebox.setStack(stack.copy());
                        stack.decrement(1);
                        
                        // Update the block state
                        world.setBlockState(pos, state.with(JukeboxBlock.HAS_RECORD, true), 3);
                        
                        // Play the disc sound (using a vanilla disc sound as placeholder)
                        world.playSound(null, pos, SoundEvents.MUSIC_DISC_CAT.value(), 
                            SoundCategory.RECORDS, 1.0f, 1.0f);
                        
                        // Start breeding animals periodically
                        if (world instanceof ServerWorld serverWorld) {
                            startBreedingEffect(serverWorld, pos);
                        }
                    }
                }
                
                return world.isClient ? ActionResult.SUCCESS : ActionResult.CONSUME;
            }
        }
        
        return ActionResult.PASS;
    }
    
    private void startBreedingEffect(ServerWorld world, BlockPos jukeboxPos) {
        // Schedule breeding attempts every 60 ticks (3 seconds)
        scheduleBreedingTick(world, jukeboxPos, 0);
    }
    
    private void scheduleBreedingTick(ServerWorld world, BlockPos jukeboxPos, int tickCount) {
        // Schedule using the server's tick scheduler (runs after 60 ticks = 3 seconds)
        world.getServer().execute(() -> {
            // Delay for next execution
            new Thread(() -> {
                try {
                    Thread.sleep(3000); // 3 seconds
                } catch (InterruptedException e) {
                    return;
                }
                
                world.getServer().execute(() -> {
                    // Check if jukebox still has a record
                    BlockState state = world.getBlockState(jukeboxPos);
                    if (!state.isOf(Blocks.JUKEBOX) || !state.get(JukeboxBlock.HAS_RECORD)) {
                        return; // Stop if music stopped
                    }
                    
                    // Verify it's our disc
                    if (world.getBlockEntity(jukeboxPos) instanceof JukeboxBlockEntity jukebox) {
                        ItemStack record = jukebox.getStack();
                        if (record.getItem() != this) {
                            return; // Not our disc
                        }
                    }
                    
                    // Perform breeding attempt
                    breedNearbyAnimals(world, jukeboxPos);
                    
                    // Schedule next tick if music is still playing (stop after ~3 minutes / 60 attempts)
                    if (tickCount < 60) {
                        scheduleBreedingTick(world, jukeboxPos, tickCount + 1);
                    }
                });
            }).start();
        });
    }
    
    private void breedNearbyAnimals(ServerWorld world, BlockPos jukeboxPos) {
        // Find all breedable PASSIVE animals only (not hostile mobs) in radius
        List<AnimalEntity> animals = world.getEntitiesByClass(
            AnimalEntity.class,
            net.minecraft.util.math.Box.of(
                net.minecraft.util.math.Vec3d.ofCenter(jukeboxPos),
                BREED_RADIUS * 2, BREED_RADIUS * 2, BREED_RADIUS * 2
            ),
            animal -> !animal.isBaby() && animal.getBreedingAge() == 0 && animal.canEat()
        );
        
        if (animals.size() < 2) return;
        
        // Group animals by type
        Map<Class<?>, List<AnimalEntity>> animalsByType = new HashMap<>();
        for (AnimalEntity animal : animals) {
            animalsByType.computeIfAbsent(animal.getClass(), k -> new ArrayList<>()).add(animal);
        }
        
        // Try to breed pairs for each type
        int totalBred = 0;
        for (List<AnimalEntity> group : animalsByType.values()) {
            if (group.size() >= 2) {
                // Find pairs that can breed (not already in love)
                for (int i = 0; i < group.size() - 1; i++) {
                    AnimalEntity animal1 = group.get(i);
                    if (animal1.isInLove()) continue;
                    
                    for (int j = i + 1; j < group.size(); j++) {
                        AnimalEntity animal2 = group.get(j);
                        if (animal2.isInLove()) continue;
                        
                        // Found a valid pair - breed them!
                        // This simulates giving them breeding items
                        animal1.lovePlayer(null);
                        animal2.lovePlayer(null);
                        
                        // Play a pleasant sound
                        world.playSound(null, animal1.getBlockPos(), 
                            SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 
                            SoundCategory.NEUTRAL, 0.5f, 1.5f);
                        
                        totalBred += 2;
                        
                        // Only breed one pair per species per cycle
                        break;
                    }
                    
                    if (totalBred > 0) break;
                }
            }
        }
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}