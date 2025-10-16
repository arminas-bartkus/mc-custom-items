package com.arminas.customitems.items;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class LightningStrikerItem extends Item {

    public LightningStrikerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            Vec3d userPos = user.getPos();
            List<PlayerEntity> nearbyPlayers = world.getEntitiesByClass(
                PlayerEntity.class,
                Box.of(userPos, 100, 100, 100),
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
                    LightningEntity lightning = new LightningEntity(EntityType.LIGHTNING_BOLT, serverWorld);
                    lightning.refreshPositionAfterTeleport(nearest.getX(), nearest.getY(), nearest.getZ());
                    serverWorld.spawnEntity(lightning);

                    user.sendMessage(Text.literal("§e⚡ Smitten " + nearest.getName().getString()), true);
                    nearest.sendMessage(Text.literal("§c⚡ You have been Smited"), false);
                }
            } else {
                user.sendMessage(Text.literal("§cNo players nearby!"), true);
            }

            user.getItemCooldownManager().set(user.getStackInHand(hand), 100);
        }

        return ActionResult.SUCCESS;
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}
