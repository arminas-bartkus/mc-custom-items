package com.arminas.customitems.items;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class LightningStrikerItem extends Item {

    private static final int STRIKE_RADIUS = 500; // 500 block radius
    private static final float LIGHTNING_DAMAGE = 10.0f; // 5 hearts of damage

    public LightningStrikerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            Vec3d userPos = user.getPos();
            List<PlayerEntity> nearbyPlayers = world.getEntitiesByClass(
                PlayerEntity.class,
                Box.of(userPos, STRIKE_RADIUS * 2, STRIKE_RADIUS * 2, STRIKE_RADIUS * 2),
                p -> p != user && !p.isSpectator()
            );

            if (!nearbyPlayers.isEmpty()) {
                PlayerEntity nearest = nearbyPlayers.stream()
                    .min((p1, p2) -> Double.compare(
                        p1.squaredDistanceTo(userPos),
                        p2.squaredDistanceTo(userPos)
                    ))
                    .orElse(null);

                if (nearest != null) {
                    // Spawn lightning that doesn't create fire
                    LightningEntity lightning = new LightningEntity(EntityType.LIGHTNING_BOLT, serverWorld);
                    lightning.refreshPositionAfterTeleport(nearest.getX(), nearest.getY(), nearest.getZ());
                    lightning.setCosmetic(true); // Cosmetic = no fire!
                    serverWorld.spawnEntity(lightning);

                    // Deal additional damage directly
                    DamageSource lightningDamage = new DamageSource(
                        serverWorld.getRegistryManager()
                            .getOrThrow(RegistryKeys.DAMAGE_TYPE)
                            .getOrThrow(DamageTypes.LIGHTNING_BOLT)
                    );
                    nearest.damage(serverWorld, lightningDamage, LIGHTNING_DAMAGE);

                    user.sendMessage(Text.literal("§e⚡ Smitten " + nearest.getName().getString()), true);
                    nearest.sendMessage(Text.literal("§c⚡ You have been Smited"), false);
                }
            } else {
                user.sendMessage(Text.literal("§cNo players nearby!"), true);
            }

            user.getItemCooldownManager().set(user.getStackInHand(hand), 600);
        }

        return ActionResult.SUCCESS;
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}