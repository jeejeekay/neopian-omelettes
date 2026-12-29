package net.igobyjake.neopianomelettes.gametest;

import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

/**
 * Automated eating test: every omelette, every bite.
 * Only uses vanilla classes and looks items up by name, so this file is the same on both loaders.
 */
public final class OmeletteChecks {
    private static final String MOD = "neopianomelettes";

    private record Omelette(String name, int nutrition, List<Expected> effects) {}
    private record Expected(Holder<MobEffect> effect, int amplifier) {}

    private static Expected fx(Holder<MobEffect> effect, int amplifier) { return new Expected(effect, amplifier); }

    private static final List<Omelette> OMELETTES = List.of(
            new Omelette("plain", 5, List.of()),
            new Omelette("bacon", 6, List.of(fx(MobEffects.REGENERATION, 10))),
            new Omelette("sausage", 6, List.of(fx(MobEffects.REGENERATION, 10))),
            new Omelette("steak", 6, List.of(fx(MobEffects.REGENERATION, 10))),
            new Omelette("sausage_ham", 8, List.of(fx(MobEffects.REGENERATION, 10))),
            new Omelette("steak_ham", 8, List.of(fx(MobEffects.REGENERATION, 10))),
            new Omelette("steak_sausage", 8, List.of(fx(MobEffects.REGENERATION, 10))),
            new Omelette("meat_feast", 10, List.of(fx(MobEffects.ABSORPTION, 0), fx(MobEffects.REGENERATION, 10))),
            new Omelette("fishy", 6, List.of(fx(MobEffects.LUCK, 0))),
            new Omelette("mushroom", 6, List.of(fx(MobEffects.HASTE, 0))),
            new Omelette("chorus", 6, List.of(fx(MobEffects.LEVITATION, 2), fx(MobEffects.SLOW_FALLING, 0))),
            new Omelette("rabbit", 8, List.of(fx(MobEffects.JUMP_BOOST, 1), fx(MobEffects.SPEED, 0))),
            new Omelette("beet", 7, List.of(fx(MobEffects.STRENGTH, 0))),
            new Omelette("glow", 7, List.of(fx(MobEffects.GLOWING, 0), fx(MobEffects.NIGHT_VISION, 0))),
            new Omelette("kelp", 6, List.of(fx(MobEffects.WATER_BREATHING, 0))),
            new Omelette("sweet", 5, List.of(fx(MobEffects.RESISTANCE, 0))),
            new Omelette("nether_shroom", 6, List.of(fx(MobEffects.FIRE_RESISTANCE, 0))),
            new Omelette("cheese", 6, List.of(fx(MobEffects.HEALTH_BOOST, 0), fx(MobEffects.ABSORPTION, 0))));

    // Their ingredients aren't here, so no recipe: eating only. (The stand-in files in src/gametest/resources get them registered.)
    private static final List<Omelette> OTHER_MODS = List.of(
            new Omelette("moon_cheese", 6, List.of(fx(MobEffects.JUMP_BOOST, 0))),
            new Omelette("amethyst_crab", 7, List.of(fx(MobEffects.REGENERATION, 0))),
            new Omelette("blessed_amethyst_crab", 7, List.of(fx(MobEffects.REGENERATION, 0))));

    private OmeletteChecks() {}

    static void check(GameTestHelper h, boolean condition, String message) {
        h.assertTrue(condition, Component.literal(message));
    }

    static Item item(String name) {
        Item item = BuiltInRegistries.ITEM.getValue(ResourceLocation.fromNamespaceAndPath(MOD, name));
        if (item == null || item == Items.AIR) throw new IllegalStateException("missing item " + MOD + ":" + name);
        return item;
    }

    private static ItemStack eat(GameTestHelper h, Player player, String name, int nutrition) {
        ItemStack stack = new ItemStack(item(name));
        check(h, stack.getMaxStackSize() == 1, name + " should not stack, max stack size is " + stack.getMaxStackSize());
        FoodProperties props = stack.get(DataComponents.FOOD);
        check(h, props != null && props.canAlwaysEat(), name + " should be edible even when full");
        check(h, props.nutrition() == nutrition, name + " should fill " + nutrition + " hunger, fills " + props.nutrition());
        return stack.finishUsingItem(h.getLevel(), player);
    }

    /** Every omelette: full -> nibbled (_2) -> partial (_3) -> nothing, right hunger and effects on every bite. */
    public static void eating(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        for (Omelette o : Stream.concat(OMELETTES.stream(), OTHER_MODS.stream()).toList()) {
            String full = o.name() + "_omelette";
            String[] stages = {full, full + "_2", full + "_3"};
            for (int i = 0; i < 3; i++) {
                p.removeAllEffects();
                ItemStack left = eat(h, p, stages[i], o.nutrition());
                if (i < 2) {
                    check(h, left.is(item(stages[i + 1])), stages[i] + " should leave " + stages[i + 1] + ", left " + left);
                } else {
                    check(h, left.isEmpty(), stages[i] + " should be used up, left " + left);
                }
                for (Expected e : o.effects()) {
                    MobEffectInstance inst = p.getEffect(e.effect());
                    check(h, inst != null && inst.getAmplifier() == e.amplifier(),
                            stages[i] + " should give " + e.effect().getRegisteredName() + " level " + (e.amplifier() + 1) + ", got " + inst);
                }
            }
        }
        // the recipes' load conditions: there is "cheese" here, but no Cataclysm
        check(h, hasRecipe(h, "cheese_omelette"), "the cheese omelette recipe didn't load");
        check(h, !hasRecipe(h, "amethyst_crab_omelette"), "the amethyst crab omelette recipe loaded without its ingredient");
        h.succeed();
    }

    private static boolean hasRecipe(GameTestHelper h, String name) {
        return h.getLevel().getServer().getRecipeManager().byKey(ResourceKey.create(Registries.RECIPE, ResourceLocation.fromNamespaceAndPath(MOD, name))).isPresent();
    }
}
