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
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MusicDiscOfLoveItem extends Item {
    private static final int BREED_RADIUS = 30;
    
    // Your custom sound event - register this in your main mod class
    public static final SoundEvent MUSIC_DISC_LOVE_SOUND = 
        SoundEvent.of(Identifier.of("customitems", "music_disc.love"));
    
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
                    // Insert the disc
                    if (world.getBlockEntity(pos) instanceof JukeboxBlockEntity jukebox) {
                        jukebox.setStack(stack.copy());
                        stack.decrement(1);
                        
                        // Update the block state
                        world.setBlockState(pos, state.with(JukeboxBlock.HAS_RECORD, true), 3);
                        
                        // Play YOUR custom disc sound
                        world.playSound(null, pos, MUSIC_DISC_LOVE_SOUND, 
                            SoundCategory.RECORDS, 4.0f, 1.0f);
                        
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
        // Schedule first breeding attempt after 3 seconds
        scheduleBreedingTick(world, jukeboxPos, 0);
    }
    
    private void scheduleBreedingTick(ServerWorld world, BlockPos jukeboxPos, int tickCount) {
        world.getServer().execute(() -> {
            new Thread(() -> {
                try {
                    Thread.sleep(3000); // 3 seconds between breeding attempts
                } catch (InterruptedException e) {
                    return;
                }
                
                world.getServer().execute(() -> {
                    // IMPORTANT: Check if jukebox still has OUR disc
                    BlockState state = world.getBlockState(jukeboxPos);
                    if (!state.isOf(Blocks.JUKEBOX) || !state.get(JukeboxBlock.HAS_RECORD)) {
                        return; // Stop - music stopped or jukebox removed
                    }
                    
                    // Verify it's specifically OUR disc
                    if (world.getBlockEntity(jukeboxPos) instanceof JukeboxBlockEntity jukebox) {
                        ItemStack record = jukebox.getStack();
                        if (!(record.getItem() instanceof MusicDiscOfLoveItem)) {
                            return; // Not our disc - stop breeding
                        }
                    } else {
                        return; // No jukebox entity - stop
                    }
                    
                    // Music is still playing - perform breeding
                    breedNearbyAnimals(world, jukeboxPos);
                    
                    // Continue breeding while music plays
                    // Most music discs are ~2-5 minutes, so 100 attempts = ~5 minutes max
                    if (tickCount < 100) {
                        scheduleBreedingTick(world, jukeboxPos, tickCount + 1);
                    }
                });
            }).start();
        });
    }
    
    private void breedNearbyAnimals(ServerWorld world, BlockPos jukeboxPos) {
        // Find all breedable animals in radius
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
                for (int i = 0; i < group.size() - 1; i++) {
                    AnimalEntity animal1 = group.get(i);
                    if (animal1.isInLove()) continue;
                    
                    for (int j = i + 1; j < group.size(); j++) {
                        AnimalEntity animal2 = group.get(j);
                        if (animal2.isInLove()) continue;
                        
                        // Breed the pair
                        animal1.lovePlayer(null);
                        animal2.lovePlayer(null);
                        
                        // Hearts effect sound
                        world.playSound(null, animal1.getBlockPos(), 
                            net.minecraft.sound.SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 
                            SoundCategory.NEUTRAL, 0.5f, 1.5f);
                        
                        totalBred += 2;
                        break;
                    }
                    
                    if (totalBred > 0) break;
                }
            }
        }
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }
}