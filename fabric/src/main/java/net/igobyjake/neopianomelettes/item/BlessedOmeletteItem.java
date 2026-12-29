package net.igobyjake.neopianomelettes.item;

import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Shines, and gives Cataclysm's Blessing of Amethyst with every bite (looked up when eaten: it's another mod's effect). */
public class BlessedOmeletteItem extends LeftoverFoodItem {
    private static final ResourceLocation BLESSING = new ResourceLocation("cataclysm", "blessing_of_amethyst");
    private static final int BLESSING_TICKS = 1800;

    public BlessedOmeletteItem(Properties properties, Supplier<? extends Item> leftover) {
        super(properties, leftover);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack rest = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide()) {
            BuiltInRegistries.MOB_EFFECT.getOptional(BLESSING).ifPresent(effect -> entity.addEffect(new MobEffectInstance(effect, BLESSING_TICKS, 0)));
        }
        return rest;
    }
}
