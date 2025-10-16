package com.arminas.customitems.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class PlayerSizeChangerItem extends Item {

    private static final Identifier SIZE_MODIFIER_ID = Identifier.of("customitems", "size_modifier");

    public PlayerSizeChangerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!world.isClient) {
            NbtComponent nbtComponent = stack.get(DataComponentTypes.CUSTOM_DATA);
            NbtCompound nbt = nbtComponent != null ? nbtComponent.copyNbt() : new NbtCompound();

            float currentSize = nbt.getFloat("size").orElse(1.0f);

            float newSize = switch ((int)(currentSize * 10)) {
                case 5 -> 1.0f;
                case 10 -> 2.0f;
                case 20 -> 4.0f;
                case 40 -> 0.5f;
                default -> 1.0f;
            };

            nbt.putFloat("size", newSize);
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));

            EntityAttributeInstance scaleAttr = user.getAttributeInstance(EntityAttributes.SCALE);
            if (scaleAttr != null) {
                scaleAttr.removeModifier(SIZE_MODIFIER_ID);
                scaleAttr.addPersistentModifier(new EntityAttributeModifier(
                    SIZE_MODIFIER_ID,
                    newSize - 1.0,
                    EntityAttributeModifier.Operation.ADD_VALUE
                ));
            }

            String sizeText = switch ((int)(newSize * 10)) {
                case 5 -> "§9Tiny (0.5x)";
                case 10 -> "§aNormal (1.0x)";
                case 20 -> "§6Large (2.0x)";
                case 40 -> "§cHuge (4.0x)";
                default -> "Normal";
            };

            user.sendMessage(Text.literal("§eSize changed to: " + sizeText), true);
            user.getItemCooldownManager().set(stack, 20);
        }

        return ActionResult.SUCCESS;
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}
