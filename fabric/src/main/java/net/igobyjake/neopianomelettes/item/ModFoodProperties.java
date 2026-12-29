package net.igobyjake.neopianomelettes.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

// Hunger, saturation and effects of each omelette. Each bite stage calls the method and builds its own
// FoodProperties (with the item it leaves behind).
// This file is identical on both loaders - change one, copy it to the other.
// Effect durations are in ticks: 20 ticks = 1 second.
public class ModFoodProperties {
    public static FoodProperties.Builder plain() {
        return food(5, 0.3F);
    }
    public static FoodProperties.Builder oneMeat() {
        return food(6, 0.4F)
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 4, 10), 1.0F);
    }
    public static FoodProperties.Builder twoMeat() {
        return food(8, 0.6F)
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 8, 10), 1.0F);
    }
    public static FoodProperties.Builder threeMeat() {
        return food(10, 0.8F)
                .effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 1.0F)
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 12, 10), 1.0F);
    }
    public static FoodProperties.Builder fishy() {
        return food(6, 0.4F)
                .effect(new MobEffectInstance(MobEffects.LUCK, 6000, 0), 1.0F);
    }
    public static FoodProperties.Builder mushroom() {
        return food(6, 0.4F)
                .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 3000, 0), 1.0F);
    }
    public static FoodProperties.Builder chorus() {
        return food(6, 0.4F)
                .effect(new MobEffectInstance(MobEffects.LEVITATION, 100, 2), 1.0F)
                .effect(new MobEffectInstance(MobEffects.SLOW_FALLING, 200, 0), 1.0F);
    }
    public static FoodProperties.Builder beet() {
        return food(7, 0.6F)
                .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0F);
    }
    public static FoodProperties.Builder rabbit() {
        return food(8, 0.9F)
                .effect(new MobEffectInstance(MobEffects.JUMP, 600, 1), 1.0F)
                .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0F);
    }
    public static FoodProperties.Builder glow() {
        return food(7, 0.6F)
                .effect(new MobEffectInstance(MobEffects.GLOWING, 3000, 0), 1.0F)
                .effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 3000, 0), 1.0F);
    }
    public static FoodProperties.Builder sweet() {
        return food(5, 0.7F)
                .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F);
    }
    public static FoodProperties.Builder kelp() {
        return food(6, 0.4F)
                .effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 1200, 0), 1.0F);
    }
    public static FoodProperties.Builder netherShroom() {
        return food(6, 0.4F)
                .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F);
    }
    // Made with other mods' food. The blessed one's Blessing of Amethyst is in BlessedOmeletteItem.
    public static FoodProperties.Builder cheese() {
        return food(6, 0.6F)
                .effect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1200, 0), 1.0F)
                .effect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 0), 1.0F);
    }
    public static FoodProperties.Builder moonCheese() {
        return food(6, 0.6F)
                .effect(new MobEffectInstance(MobEffects.JUMP, 600, 0), 1.0F);
    }
    public static FoodProperties.Builder amethystCrab() {
        return food(7, 0.6F)
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F);
    }
    public static FoodProperties.Builder blessedAmethystCrab() {
        return food(7, 0.8F)
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F);
    }

    private static FoodProperties.Builder food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).alwaysEdible();
    }
}
