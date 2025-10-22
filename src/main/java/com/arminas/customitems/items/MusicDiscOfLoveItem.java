package com.arminas.customitems.items;

import com.arminas.customitems.network.StopJukeboxSoundPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.entity.JukeboxBlockEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.network.ServerPlayerEntity;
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
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class MusicDiscOfLoveItem extends Item {
    private static final int BREED_RADIUS = 30;
    private static final int BREED_INTERVAL_TICKS = 60; // 3 seconds
    
    // Track active jukeboxes to prevent duplicate breeding tasks
    private static final Map<BlockPos, UUID> activeJukeboxes = new ConcurrentHashMap<>();
    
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
        // Generate unique ID for this jukebox session
        UUID sessionId = UUID.randomUUID();
        activeJukeboxes.put(jukeboxPos, sessionId);
        
        // Schedule breeding using server tick scheduler (proper way)
        scheduleBreedingTick(world, jukeboxPos, sessionId, 0);
    }
    
    private void scheduleBreedingTick(ServerWorld world, BlockPos jukeboxPos, UUID sessionId, int tickCount) {
        // Schedule next breeding attempt after BREED_INTERVAL_TICKS
        world.getServer().execute(() -> {
            // Wait for the specified number of ticks
            waitTicks(world, BREED_INTERVAL_TICKS, () -> {
                // Check if this session is still active
                UUID currentSession = activeJukeboxes.get(jukeboxPos);
                if (currentSession == null || !currentSession.equals(sessionId)) {
                    return; // Session ended - stop breeding
                }
                
                // Check if jukebox still has OUR disc
                BlockState state = world.getBlockState(jukeboxPos);
                if (!state.isOf(Blocks.JUKEBOX) || !state.get(JukeboxBlock.HAS_RECORD)) {
                    activeJukeboxes.remove(jukeboxPos); // Clean up
                    return; // Stop - music stopped or jukebox removed
                }
                
                // Verify it's specifically OUR disc
                if (world.getBlockEntity(jukeboxPos) instanceof JukeboxBlockEntity jukebox) {
                    ItemStack record = jukebox.getStack();
                    if (!(record.getItem() instanceof MusicDiscOfLoveItem)) {
                        activeJukeboxes.remove(jukeboxPos); // Clean up
                        return; // Not our disc - stop breeding
                    }
                } else {
                    activeJukeboxes.remove(jukeboxPos); // Clean up
                    return; // No jukebox entity - stop
                }
                
                // Music is still playing - perform breeding
                breedNearbyAnimals(world, jukeboxPos);
                
                // Continue breeding while music plays (max 100 attempts = ~5 minutes)
                if (tickCount < 100) {
                    scheduleBreedingTick(world, jukeboxPos, sessionId, tickCount + 1);
                } else {
                    activeJukeboxes.remove(jukeboxPos); // Clean up after max attempts
                }
            });
        });
    }
    
    // Helper method to wait for ticks properly
    private void waitTicks(ServerWorld world, int ticks, Runnable callback) {
        waitTicksRecursive(world, ticks, 0, callback);
    }
    
    private void waitTicksRecursive(ServerWorld world, int totalTicks, int currentTick, Runnable callback) {
        if (currentTick >= totalTicks) {
            callback.run();
            return;
        }
        
        world.getServer().execute(() -> {
            waitTicksRecursive(world, totalTicks, currentTick + 1, callback);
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
    
    // Call this when disc is removed from jukebox to immediately stop breeding
    public static void stopBreeding(BlockPos jukeboxPos) {
        activeJukeboxes.remove(jukeboxPos);
    }
    
    // Send packet to all clients to stop the sound
    public static void stopSound(ServerWorld world, BlockPos jukeboxPos) {
        StopJukeboxSoundPayload payload = new StopJukeboxSoundPayload(jukeboxPos);
        
        // Send to all players in the world
        for (ServerPlayerEntity player : world.getPlayers()) {
            ServerPlayNetworking.send(player, payload);
        }
    }
}