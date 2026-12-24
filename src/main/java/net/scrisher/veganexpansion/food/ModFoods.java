package net.scrisher.veganexpansion.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;

public class ModFoods extends Foods {
    public static final FoodProperties TOFU = new FoodProperties.Builder().nutrition(4).saturationModifier(0.6F).build();
    public static final FoodProperties SMOKED_TOFU = new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build();
    public static final FoodProperties SEITAN = new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).build();
    public static final FoodProperties SOY_OIL = new FoodProperties.Builder().nutrition(6).saturationModifier(0.1F).alwaysEdible().build();
}