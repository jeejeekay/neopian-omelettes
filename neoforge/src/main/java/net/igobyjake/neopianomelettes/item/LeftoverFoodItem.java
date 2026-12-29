package net.igobyjake.neopianomelettes.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

/** A food that leaves the next bite stage behind when eaten. Newer versions do this with a food setting (usingConvertsTo). */
public class LeftoverFoodItem extends Item {
    private final Supplier<? extends Item> leftover;

    /** leftover: the next stage, or null for the last bite */
    public LeftoverFoodItem(Properties properties, Supplier<? extends Item> leftover) {
        super(properties);
        this.leftover = leftover;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack rest = super.finishUsingItem(stack, level, entity);
        if (leftover == null) return rest;
        if (entity instanceof Player player && player.getAbilities().instabuild) return rest;
        ItemStack left = new ItemStack(leftover.get());
        if (rest.isEmpty()) return left;
        if (entity instanceof Player player && !player.getInventory().add(left)) player.drop(left, false);
        return rest;
    }
}
